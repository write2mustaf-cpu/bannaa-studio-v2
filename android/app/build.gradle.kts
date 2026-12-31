import java.security.KeyStore
import java.security.MessageDigest
import java.util.zip.ZipFile
import java.util.Properties
import java.io.File

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "ai.m3ecanvas"
    compileSdk = 36

    defaultConfig {
        applicationId = "ai.m3ecanvas.app"
        minSdk = 29
        targetSdk = 36
        versionCode = 29
        versionName = "1.17.0"
        vectorDrawables.useSupportLibrary = true
        resourceConfigurations += listOf("en", "ar")
    }

    signingConfigs {
        /* the store key, if it is on this machine; a checkout without it still builds for testing */
        create("release") {
            val props = Properties()
            val file = rootProject.file("keystore.properties")
            if (file.exists()) props.load(file.inputStream())
            val store = fileOf(props.getProperty("storeFile") ?: System.getenv("M3E_KEYSTORE") ?: "")
            if (store != null && store.exists()) {
                storeFile = store
                storePassword = props.getProperty("storePassword") ?: System.getenv("M3E_STORE_PASSWORD")
                keyAlias = props.getProperty("keyAlias") ?: "m3e"
                keyPassword = props.getProperty("keyPassword") ?: System.getenv("M3E_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            isMinifyEnabled = false
        }
        /* what the macrobenchmark drives: the release build, signed with the local key, and profileable */
        create("benchmark") {
            initWith(getByName("release"))
            signingConfig = signingConfigs.getByName("debug")
            matchingFallbacks += listOf("release")
            isProfileable = true
            applicationIdSuffix = ".benchmark"
        }
        release {
            /* the icons package alone is tens of megabytes; R8 keeps only what is drawn */
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = if (signingConfigs.getByName("release").storeFile != null) {
                signingConfigs.getByName("release")
            } else {
                signingConfigs.getByName("debug")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    /* the certificate the installed copy must carry, read from the key that signs this build */
    val signingDigest: String = run {
        val props = Properties()
        val file = rootProject.file("keystore.properties")
        if (file.exists()) props.load(file.inputStream())
        val store = fileOf(props.getProperty("storeFile") ?: System.getenv("M3E_KEYSTORE") ?: "")
            ?: fileOf("${System.getProperty("user.home")}/.android/debug.keystore")
        val password = props.getProperty("storePassword") ?: System.getenv("M3E_STORE_PASSWORD") ?: "android"
        val alias = props.getProperty("keyAlias") ?: "m3e"
        try {
            val ks = KeyStore.getInstance(KeyStore.getDefaultType())
            ks.load(store!!.inputStream(), password.toCharArray())
            val name = if (ks.containsAlias(alias)) alias else ks.aliases().toList().firstOrNull().orEmpty()
            val cert = ks.getCertificate(name)
            MessageDigest.getInstance("SHA-256").digest(cert.encoded).joinToString("") { "%02x".format(it) }
        } catch (e: Exception) {
            ""
        }
    }
    defaultConfig {
        buildConfigField("String", "SIGNING_SHA256", "\"$signingDigest\"")
    }

    androidResources {
        /* fonts are memory-mapped by the platform, so they are stored rather than deflated */
        noCompress += listOf("ttf", "otf")
    }

    packaging {
        resources.excludes += setOf(
            "/META-INF/{AL2.0,LGPL2.1}",
            /* BouncyCastle's post-quantum tables: 1.2 MB of data nothing here reads */
            "org/bouncycastle/pqc/**",
        )
    }

    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }

    testOptions {
        unitTests.isIncludeAndroidResources = true
        unitTests.all {
            /* store screenshots are written only when asked: -Dm3e.shots=<dir> */
            it.systemProperty("m3e.shots", System.getProperty("m3e.shots") ?: "")
            /* a build machine without Maven reach can point Robolectric at a local jar folder */
            System.getenv("ROBOLECTRIC_DEPS")?.let { dir ->
                it.systemProperty("robolectric.offline", "true")
                it.systemProperty("robolectric.dependency.dir", dir)
            }
        }
    }
}

/* the runtime dex a built APK carries, taken from the :runtime module's own build */
val runtimeDexAssets = layout.buildDirectory.dir("generated/runtimeAssets")

/*
 * The release runtime, not the debug one: R8 shrinks the code a built APK carries from ~3.9 MB of
 * dex to ~0.5 MB, and that saving is copied into every app the studio produces.
 */
val bundleRuntimeDex = tasks.register("bundleRuntimeDex") {
    dependsOn(":runtime:assembleRelease")
    val runtimeApk = project(":runtime").layout.buildDirectory.file("outputs/apk/release/runtime-release-unsigned.apk")
    inputs.file(runtimeApk)
    outputs.dir(runtimeDexAssets)
    doLast {
        val out = runtimeDexAssets.get().asFile
        out.deleteRecursively()
        val dexDir = File(out, "runtime").apply { mkdirs() }
        ZipFile(runtimeApk.get().asFile).use { zip ->
            zip.entries().asSequence()
                .filter { it.name.matches(Regex("classes\\d*\\.dex")) }
                .forEach { entry ->
                    File(dexDir, entry.name).outputStream().use { o -> zip.getInputStream(entry).copyTo(o) }
                }
        }
    }
}

android.sourceSets["main"].assets.srcDir(runtimeDexAssets)

tasks.matching { it.name.startsWith("merge") && it.name.endsWith("Assets") }.configureEach {
    dependsOn(bundleRuntimeDex)
}

/* lint reads the same generated assets, so it has to wait for the dex like the merge does */
tasks.matching { it.name.lowercase().contains("lint") }.configureEach {
    dependsOn(bundleRuntimeDex)
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2025.09.00")
    implementation(composeBom)
    androidTestImplementation(composeBom)

    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.activity:activity-compose:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.4")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.9.4")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3:1.4.0")
    implementation("androidx.compose.material3:material3-window-size-class:1.4.0")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")
    /* ships the baseline profile written beside the sources, so the first frames come up warm */
    implementation("androidx.profileinstaller:profileinstaller:1.4.1")

    /* the APK builder signs in-app: apksig is a pure-Java v2/v3 signer, bouncycastle makes the key */
    implementation("com.android.tools.build:apksig:8.7.3")
    implementation("org.bouncycastle:bcpkix-jdk18on:1.78.1")

    debugImplementation("androidx.compose.ui:ui-tooling")
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.jetbrains.kotlin:kotlin-compiler-embeddable:2.5.0")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.11.0")
    testImplementation("org.json:json:20240303")
    testImplementation("org.robolectric:robolectric:4.14.1")
    testImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}

/** the keystore path from keystore.properties, resolved against the module or the machine */
fun fileOf(path: String): File? {
    if (path.isBlank()) return null
    val f = File(path)
    return if (f.isAbsolute) f else rootProject.file(path)
}

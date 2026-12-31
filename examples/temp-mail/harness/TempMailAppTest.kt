// Not part of the app: scripts/build-example.sh copies this file into
// android/app/src/test/kotlin/ai/m3ecanvas/ inside a scratch copy of android/, builds there, and
// throws the copy away. The app tree in this repository is never modified.
package ai.m3ecanvas

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.view.View
import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.onAllNodesWithText
import androidx.test.core.app.ApplicationProvider
import ai.m3ecanvas.build.BuildEngine
import ai.m3ecanvas.build.BuildRequest
import ai.m3ecanvas.build.PackageSeal
import ai.m3ecanvas.build.SigningKeys
import ai.m3ecanvas.core.Doc
import ai.m3ecanvas.core.DocJson
import ai.m3ecanvas.core.Seal
import ai.m3ecanvas.ui.AppModel
import ai.m3ecanvas.ui.Route
import ai.m3ecanvas.ui.App as M3EApp
import com.android.apksig.ApkVerifier
import java.io.File
import java.io.FileOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Builds the Temp Mail design with Bannaa Studio's own builder and writes the results out:
 * the screens as pictures, the signed APK, the design file, the build log and the Studio project.
 * Everything lands in -Dm3e.demo=<dir> (default build/demo) so the repository can carry the evidence.
 */
private fun demoDir(): File =
    File(System.getProperty("m3e.demo") ?: "build/demo").apply { mkdirs() }

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w412dp-h892dp-xxhdpi")
class TempMailShotsTest {

    @get:Rule
    val compose = createAndroidComposeRule<ComponentActivity>()

    private fun model(): AppModel = AppModel(ApplicationProvider.getApplicationContext()).apply {
        finishWelcome()
        openProjectFrom(TempMailFixture.APP_NAME, TempMailFixture.design())
        go(Route.Preview)
    }

    private fun shot(name: String) {
        compose.waitForIdle()
        val view: View = compose.activity.window.decorView
        if (view.width == 0) {
            val metrics = compose.activity.resources.displayMetrics
            view.measure(
                View.MeasureSpec.makeMeasureSpec(metrics.widthPixels, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(metrics.heightPixels, View.MeasureSpec.EXACTLY),
            )
            view.layout(0, 0, metrics.widthPixels, metrics.heightPixels)
        }
        val bitmap = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
        view.draw(Canvas(bitmap))
        FileOutputStream(File(demoDir(), "$name.png")).use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    /**
     * Robolectric cannot deliver touch at every position, so the tap runs the semantics action of the
     * smallest clickable node that covers the label: a Button draws its text in one node and its tap
     * target in an empty box over it, so matching on the text alone finds nothing to click.
     */
    private fun tap(label: String) {
        val text = compose.onAllNodesWithText(label).fetchSemanticsNodes()
        assertTrue("no node carrying \"$label\"", text.isNotEmpty())
        val centre = text.first().boundsInRoot.center
        val target = compose.onAllNodes(hasClickAction()).fetchSemanticsNodes()
            .filter { it.boundsInRoot.contains(centre) }
            .minByOrNull { it.boundsInRoot.width * it.boundsInRoot.height }
        assertNotNull("\"$label\" carries no click action", target)
        target!!.config[SemanticsActions.OnClick].action!!.invoke()
        compose.waitForIdle()
    }

    @Test
    fun rendersTheThreeScreens() {
        val m = model()
        compose.setContent { M3EApp(m) }
        compose.waitForIdle()
        shot("1-inbox")

        tap("team@figma.com")
        shot("2-message")

        tap("Back to inbox")
        tap("New address")
        shot("3-address")
    }
}

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class TempMailBuildTest {

    @Test
    fun theBuilderMakesASignedApkOfTheDesign() {
        val context: Context = ApplicationProvider.getApplicationContext()
        SigningKeys.create(context, "tempmail", "tempmail-pass", TempMailFixture.APP_NAME)

        val doc = TempMailFixture.design()
        val docJson = DocJson.encodeToString(Doc.serializer(), doc)
        val lines = mutableListOf<String>()
        val out = BuildEngine(context).build(
            BuildRequest(
                title = TempMailFixture.APP_NAME,
                docJson = docJson,
                variant = "release",
                kind = BuildRequest.KIND_APK,
                packageName = TempMailFixture.PACKAGE,
                versionCode = 1,
                versionName = "1.0",
                appName = TempMailFixture.APP_NAME,
                keyAlias = "tempmail",
                keyPassword = "tempmail-pass",
            ),
            onProgress = { _, _ -> },
            onLine = { lines += it },
        )
        assertTrue(out.message, out.ok)

        val dir = demoDir()
        val apk = out.apk!!.copyTo(File(dir, "temp-mail.apk"), overwrite = true)
        File(dir, "design.json").writeText(docJson)
        File(dir, "build.log").writeText(lines.joinToString("\n"))
        val srcRoot = out.sources ?: File(out.log.parentFile, "project")
        assertTrue("the Studio project must be written beside the log", srcRoot.isDirectory)
        zipTree(srcRoot, File(dir, "temp-mail-studio-project.zip"))

        /* the file a device would read */
        val verified = ApkVerifier.Builder(apk).build().verify()
        assertTrue("the apk must verify: ${verified.errors}", verified.isVerified)

        ZipFile(apk).use { zip ->
            listOf("AndroidManifest.xml", "resources.arsc", "classes.dex", "res/mipmap/ic_launcher.png")
                .forEach { assertNotNull("$it is missing", zip.getEntry(it)) }
            assertNull("a protected apk keeps its design sealed", zip.getEntry("assets/m3e/design.json"))
            val payload = zip.getInputStream(zip.getEntry("assets/m3e/payload.bin")).readBytes()
            val manifest = Seal.manifestFromJson(
                zip.getInputStream(zip.getEntry("assets/m3e/seal.json")).readBytes().decodeToString(),
            )!!
            val cert = verified.signerCertificates.first()
            val opened = PackageSeal.open(payload, manifest, cert)
            assertNotNull("the design must open with the apk's own certificate", opened)
            val back = DocJson.decodeFromString(Doc.serializer(), opened!!.first)
            assertEquals("three screens travel inside the apk", 3, back.frames.size)
            assertEquals("Temp Mail", back.title)
        }
    }

    private fun zipTree(root: File, into: File) {
        ZipOutputStream(FileOutputStream(into).buffered()).use { zos ->
            root.walkTopDown().filter { it.isFile }.forEach { f ->
                val name = f.relativeTo(root).invariantSeparatorsPath
                zos.putNextEntry(ZipEntry(name))
                f.inputStream().use { it.copyTo(zos) }
                zos.closeEntry()
            }
        }
    }
}

# Building from source — البناء من المصدر

Two different builds live in this project, and they are easy to confuse:

| Build | Where it runs | What it produces |
|---|---|---|
| **Gradle build** | a computer, or CI | the studio app itself |
| **On-device build** | the phone, inside the studio | an APK of the design you drew |

This page covers the first. For the second, see [../android/BUILD.md](../android/BUILD.md).

## Requirements

| Tool | Version | Notes |
|---|---|---|
| JDK | 17 | the Gradle scripts compile with Java 17 |
| Android SDK | `platforms;android-36` | `compileSdk = 36` |
| Android build tools | `build-tools;36.0.0` | `aapt2`, `apksigner`, `zipalign` |
| Gradle | wrapper only | `./gradlew` downloads the pinned version; do not install Gradle separately |

`ANDROID_HOME` (or `ANDROID_SDK_ROOT`) must point at the SDK, and `JAVA_HOME` at the JDK.

## Commands

```bash
cd android

./gradlew :app:testDebugUnitTest     # unit and Robolectric tests
./gradlew :app:assembleDebug         # debug APK
./gradlew :app:assembleRelease       # release APK: R8 and shrunk resources
./gradlew :macrobenchmark:assemble   # startup measurement module
```

Outputs:

```
android/app/build/outputs/apk/debug/app-debug.apk
android/app/build/outputs/apk/release/app-release.apk
```

## Signing a release

The Gradle script reads `android/keystore.properties` if it exists, and otherwise falls back to the
environment:

```properties
# android/keystore.properties — git-ignored, never committed
storeFile=/absolute/path/release.jks
storePassword=…
keyAlias=m3e
keyPassword=…
```

```bash
export M3E_KEYSTORE=/absolute/path/release.jks
export M3E_STORE_PASSWORD=…
export M3E_KEY_PASSWORD=…
```

Without either, the release variant is signed with the debug key. That build runs, but it cannot
update over an installed release build, and it must not be published.

## Verify what you built

```bash
apksigner verify --print-certs android/app/build/outputs/apk/release/app-release.apk
sha256sum android/app/build/outputs/apk/release/app-release.apk
```

The first command prints the certificate. If it says `CN=Android Debug`, the file is not a release
build, whatever its folder is called.

## The release that CI builds

[`.github/workflows/release.yml`](../.github/workflows/release.yml) builds a signed APK when a `v*` tag
is pushed and attaches it to the release page. It needs three repository secrets:

| Secret | Content |
|---|---|
| `M3E_KEYSTORE_BASE64` | the `.jks` file, base64-encoded (`base64 -w0 release.jks`) |
| `M3E_STORE_PASSWORD` | store password |
| `M3E_KEY_PASSWORD` | key password |

With no secrets configured the workflow builds nothing and prints a warning — it will not publish a
debug-signed file that looks like a release. With secrets, it verifies the certificate and fails if
the signer is the debug key.

## Repository checks

```bash
./scripts/verify.sh                # app-file checksums, links, secrets — no JDK needed
./scripts/verify.sh --with-tests   # the same, plus the unit suite
```

`verify.sh` is what CI runs on every pull request (the `docs` job). It fails on a changed app file, a
broken relative link, or a key-shaped string in the tree.

---

## بالعربية — ملخّص

| البناء | أين يعمل | ماذا ينتج |
|---|---|---|
| بناء Gradle | حاسوب أو CI | تطبيق الاستوديو نفسه |
| البناء داخل الجهاز | الهاتف، داخل التطبيق | APK للتصميم الذي رسمته |

المتطلبات: **JDK 17** و**Android SDK** فيه `platforms;android-36` و`build-tools;36.0.0`؛ وGradle
يأتي مع المستودع عبر `./gradlew`.

```bash
cd android
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleRelease
```

التوقيع عبر `android/keystore.properties` (متجاهَل من Git) أو متغيرات `M3E_KEYSTORE`,
`M3E_STORE_PASSWORD`, `M3E_KEY_PASSWORD`. وبلا مفتاح يُستخدم مفتاح التصحيح — للتجربة فقط، ولا يصلح
للنشر ولا للتحديث فوق نسخة موقّعة بمفتاح آخر.

للتحقق: `apksigner verify --print-certs` ثم `sha256sum`. وللفحص الشامل: `./scripts/verify.sh`.

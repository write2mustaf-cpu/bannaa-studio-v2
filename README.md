<p align="center">
  <img src="assets/branding/banner.png" alt="Bannaa Studio" width="100%">
</p>

<h1 align="center">Bannaa Studio</h1>

<p align="center">
  <b>A native Android design studio that builds and signs its own APKs — on the phone.</b><br>
  Draw Material 3 Expressive screens, preview them as they will run, and produce a signed APK<br>
  without a computer, a build server, or a network connection.
</p>

<p align="center">
  <a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/actions/workflows/ci.yml">
    <img alt="Build status" src="https://github.com/write2mustaf-cpu/bannaa-studio-v2/actions/workflows/ci.yml/badge.svg?branch=main">
  </a>
  <a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/releases/latest">
    <img alt="Latest release" src="https://img.shields.io/github/v/release/write2mustaf-cpu/bannaa-studio-v2?style=flat-square&label=release">
  </a>
  <a href="LICENSE">
    <img alt="License" src="https://img.shields.io/github/license/write2mustaf-cpu/bannaa-studio-v2?style=flat-square">
  </a>
  <a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/stargazers">
    <img alt="Stars" src="https://img.shields.io/github/stars/write2mustaf-cpu/bannaa-studio-v2?style=flat-square">
  </a>
  <a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/network/members">
    <img alt="Forks" src="https://img.shields.io/github/forks/write2mustaf-cpu/bannaa-studio-v2?style=flat-square">
  </a>
  <a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/graphs/contributors">
    <img alt="Contributors" src="https://img.shields.io/github/contributors/write2mustaf-cpu/bannaa-studio-v2?style=flat-square">
  </a>
  <a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/issues">
    <img alt="Issues" src="https://img.shields.io/github/issues/write2mustaf-cpu/bannaa-studio-v2?style=flat-square">
  </a>
</p>

<p align="center">
  <img alt="Android 10+" src="https://img.shields.io/badge/Android-10%2B%20(API%2029)-3DDC84?style=flat-square&logo=android&logoColor=white">
  <img alt="Kotlin 2.2.21" src="https://img.shields.io/badge/Kotlin-2.2.21-7F52FF?style=flat-square&logo=kotlin&logoColor=white">
  <img alt="Jetpack Compose" src="https://img.shields.io/badge/Compose%20BOM-2025.09.00-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white">
  <img alt="No WebView" src="https://img.shields.io/badge/WebView-none-critical?style=flat-square">
  <img alt="Offline" src="https://img.shields.io/badge/works-offline-1E6B3A?style=flat-square">
</p>

<p align="center">
  <a href="#install">Install</a> ·
  <a href="#features">Features</a> ·
  <a href="#build-from-source">Build</a> ·
  <a href="#architecture">Architecture</a> ·
  <a href="#documentation">Docs</a> ·
  <a href="docs/README.ar.md">العربية</a> ·
  <a href="CONTRIBUTING.md">Contributing</a> ·
  <a href="SECURITY.md">Security</a> ·
  <a href="#official-links--support">Support</a>
</p>

---

## Overview

Bannaa Studio (بنّاء ستوديو) is a complete design tool that lives on an Android phone. You build a
screen by placing parts on a 412×892 canvas, you inspect and adjust them in a properties panel, you
preview the result with the same renderer the canvas uses, and then you export it — as a **signed
APK**, assembled inside the app, on the device, offline.

The interesting part is not that it draws rectangles. It is that the app contains a small Android
build toolchain: it writes binary XML, packs a resource table, compiles and merges a `dex`, signs the
archive with `apksig` (v2/v3), and then re-reads the file it just produced to prove the signature
before telling you the build succeeded.

| | |
|---|---|
| **Package** | `ai.m3ecanvas.app` |
| **Version** | 1.17.0 (versionCode 29) |
| **Platform** | Android 10 and up — `minSdk 29`, `targetSdk 36`, `compileSdk 36` |
| **Built with** | Kotlin 2.2.21 · Jetpack Compose (BOM 2025.09.00) · Material 3 Expressive |
| **Modules** | `app` · `runtime` · `macrobenchmark` |
| **Languages** | Arabic, English, Russian, Hindi, Japanese, Korean, Simplified Chinese |
| **Download size** | 8,894,522 bytes (1.17.0) |

## Screenshots

<p align="center">
  <a href="docs/screenshots.md"><img src="assets/screenshots/1-projects.png" alt="Projects" width="200"></a>
  <a href="docs/screenshots.md"><img src="assets/screenshots/2-designer.png" alt="Designer" width="200"></a>
  <a href="docs/screenshots.md"><img src="assets/screenshots/4-inspector.png" alt="Inspector" width="200"></a>
  <a href="docs/screenshots.md"><img src="assets/screenshots/7-build.png" alt="Build" width="200"></a>
</p>

<p align="center">
  <sub><b>Projects</b> · <b>Designer</b> · <b>Inspector</b> · <b>Build</b> — 26 images in the
  <a href="docs/screenshots.md">full gallery</a></sub>
</p>

They are renders of the app's own Compose tree, produced by the app's screenshot tests at real device
resolutions (1236×2196 for a 412dp phone, 840dp tablet, 320dp narrow phone, light and dark). They are
not hand-drawn mockups. What a render cannot show is hardware behaviour — touch feedback, animation
timing, a real keyboard — and for that a device capture is still wanted.

```bash
cd android && ./gradlew :app:testDebugUnitTest -Dm3e.shots=/tmp/shots \
  --tests 'ai.m3ecanvas.StoreShots*' --tests 'ai.m3ecanvas.PanelShotsTests'
```

## Features

### Core

| Feature | What it does |
|---|---|
| **Visual designer** | A rail of panels (parts, add, layers, theme, assistant, properties), a tool strip, phone frames at 412×892 plus desktop frames, drag with alignment guides, selection grips, dashed action arrows. From 840dp the rail, canvas and panel stand as three columns. |
| **Properties inspector** | Three tabs: position and size, appearance (margins, padding, border, shadow, radius), and typography. |
| **Layers panel** | Search, tree, drag to reorder, lock, rename, duplicate. |
| **Preview** | One screen large, taps follow the transitions you drew, long screens scroll, timers count down and can be paused and reset. |
| **Projects** | Live thumbnails drawn by the same renderer as the canvas. Six templates, each in its own palette: reading list, budget, trips, workout log, plant care, pantry. Search, import, export, deep links. |
| **In-app APK builder** | Binary XML, resource table, icon, runtime `dex`, `apksig` v2/v3 signing, in a separate `:builder` process, with a step-by-step log, cancellation, then install or share. |
| **Build verification** | `ApkCheck` re-reads the produced APK and verifies the signature before the build is reported as done. |
| **Seven languages** | Full interface translation including a right-to-left Arabic layout. |

### Advanced

| Feature | What it does |
|---|---|
| **AI assistant, your endpoint** | Any OpenAI-shaped endpoint with your own key. It drafts a whole design or edits what is on screen; nothing is applied until you press apply. |
| **Key storage** | The assistant key is encrypted with AES-GCM in the Android Keystore — never in plain text, never in a log. |
| **Themes** | One colour drives the whole interface, and the exported project carries its own theme. |
| **Library shelf** | A switch that changes what the exported project carries with it. |
| **21 bundled typefaces** | Bundled, not downloaded, so a design opens the same way offline. |
| **Baseline profiles** | A `macrobenchmark` module measures startup and the profile, so performance regressions are measured rather than guessed. |
| **No account, no tracking** | No sign-up, no analytics, no telemetry. The network is used only when you press send to your own assistant endpoint. |

## Install

### Download the APK

| Source | What you get |
|---|---|
| [**Latest release**](https://github.com/write2mustaf-cpu/bannaa-studio-v2/releases/latest) | the current APK, attached to the release page |
| [`dist/bannaa-studio-1.17.0.apk`](dist/bannaa-studio-1.17.0.apk) | the same file, in the repository |
| [`dist/bannaa-studio-1.16.0.apk`](dist/bannaa-studio-1.16.0.apk) | the previous version |

```bash
# verify before you install
sha256sum bannaa-studio-1.17.0.apk
# f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814
```

1. Download the APK to the phone.
2. Allow installing from this source when Android asks (Settings → Apps → Special access → Install
   unknown apps). The app requests the same permission, because it installs the APKs you build.
3. Open the file and install.
4. Updating over an installed copy works when the signing key matches. **No signing key is stored in
   this repository** — see [docs/releases.md](docs/releases.md).

Requirements: Android 10 (API 29) or newer. Permissions requested: `INTERNET` (your assistant
endpoint only), `REQUEST_INSTALL_PACKAGES` (to install what you build), `POST_NOTIFICATIONS` (build
progress). There is no account and no background service.

Full details, including first-run steps: [docs/installation.md](docs/installation.md).

## Usage

| Step | What you do |
|---|---|
| 1 | **New project** — pick one of the six templates, or start from an empty canvas. |
| 2 | **Design** — drag parts from the rail, position them with the guides, adjust them in the inspector. |
| 3 | **Preview** — see the screen as it will run, with your transitions. |
| 4 | **Build** — the `:builder` process assembles and signs the APK, logging every step. |
| 5 | **Install or share** — install it straight away, or share the file. |

The assistant is optional: add an endpoint and a key in the assistant panel, describe the screen you
want, read the proposal, then apply it.

## Build from source

**Requirements:** JDK 17 and an Android SDK with `platforms;android-36` and `build-tools;36.0.0`.
Gradle itself is not needed — the wrapper is in the repository.

```bash
export JAVA_HOME=/path/to/jdk-17
export ANDROID_HOME=/path/to/android-sdk

cd android
./gradlew :app:testDebugUnitTest     # the unit suite
./gradlew :app:assembleDebug         # a debug APK
./gradlew :app:assembleRelease       # R8 + shrunk resources
```

Output: `android/app/build/outputs/apk/{debug,release}/`.

**Signing a release.** Put `keystore.properties` in `android/` (git-ignored), or set the environment
variables the Gradle script already reads:

```properties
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

Without a key the release variant falls back to the debug key, for testing only. CI does the same
thing through [`.github/workflows/release.yml`](.github/workflows/release.yml), and **refuses** to
publish a debug-signed file.

More: [docs/building.md](docs/building.md) for the Gradle side, and
[`android/BUILD.md`](android/BUILD.md) for how the app builds an APK on the device.

## Architecture

```mermaid
flowchart TB
    subgraph device["On the phone — no network needed"]
        UI["app · Compose UI<br/>designer · preview · inspector · layers"]
        MODEL["app · project model<br/>kotlinx.serialization"]
        ASST["app · assistant client<br/>your endpoint, your key"]
        BUILDER["app · :builder process<br/>APK assembler"]
        RUNTIME["runtime · code shipped<br/>inside every built APK"]
        APK["signed APK<br/>apksig v2/v3"]
        CHECK["ApkCheck<br/>re-reads and verifies"]

        UI --> MODEL
        MODEL --> BUILDER
        ASST -.->|"only when you press send"| MODEL
        BUILDER --> RUNTIME
        BUILDER --> APK
        APK --> CHECK
    end
```

| Module | Responsibility |
|---|---|
| `android/app` | The studio: Compose UI, the project model, the assistant client, and the APK builder. |
| `android/runtime` | The code that is compiled into every APK the studio produces. |
| `android/macrobenchmark` | Startup and baseline-profile measurement. |

Rules the code does not break: no WebView and no web assets anywhere; the builder runs in its own
process; a build is not reported as successful until the produced file has been read back and its
signature verified.

Deeper: [docs/architecture.md](docs/architecture.md) and the file-by-file map in
[docs/source-map.md](docs/source-map.md).

## Quality and testing

| What | Result |
|---|---|
| Unit and Robolectric tests | **324 tests, 0 failures, 0 errors**, 27 skipped with a stated reason — 61 test files |
| CI on every pull request | `build` (assemble + tests), `docs`, `analyze (java-kotlin)` with CodeQL, `dependency-review` |
| Repository checks | `./scripts/verify.sh` — app-file checksums, every relative link, no key-shaped strings |
| Dependency alerts | Dependabot, grouped; the open alerts are build-tool classpath only and are explained in [SECURITY.md](SECURITY.md) |
| Signed releases | built in CI from secrets, and rejected if the signer is the debug key |

Nothing in this table is an estimate. The counts come from the runs recorded in
[docs/verification.md](docs/verification.md).

```bash
./scripts/verify.sh                # files, links, secrets — no JDK needed
./scripts/verify.sh --with-tests   # and the unit suite
```

## Repository layout

```
bannaa-studio-v2/
├── android/                 the app — changed only on explicit request
│   ├── app/                 UI, model, APK builder
│   ├── runtime/             code shipped inside every built APK
│   ├── macrobenchmark/      startup measurement
│   └── BUILD.md             how an APK is built on the phone
├── dist/                    ready-made APKs and their checksums
├── examples/temp-mail/      an app built with the builder: signed APK, design, pictures
├── assets/branding/         logo, banner, social preview
├── docs/                    architecture, features, install, build, FAQ, releases, verification
├── scripts/                 verify.sh, check-links.py, setup-repo-settings.sh, build-example.sh
├── .github/                 workflows, Dependabot, CODEOWNERS, issue and PR templates
├── CHANGELOG.md             release history, quoting commit subjects unchanged
├── CONTRIBUTING.md          how to contribute
├── SECURITY.md              security policy and private reporting
├── CODE_OF_CONDUCT.md       conduct
├── SUPPORT.md               official channels
├── PARITY.md                the original specification record
└── LICENSE · NOTICE         MIT licence and source notices
```

## Documentation

| Document | What is in it |
|---|---|
| [docs/README.md](docs/README.md) | the documentation index |
| [docs/features.md](docs/features.md) | every feature, in detail |
| [docs/usage.md](docs/usage.md) | the walkthrough: empty phone to installed APK |
| [docs/screenshots.md](docs/screenshots.md) | the gallery: 26 images of the real interface |
| [docs/roadmap.md](docs/roadmap.md) | what is next, what is refused, and why |
| [docs/dependencies.md](docs/dependencies.md) | Dependabot updates, and why they wait |
| [docs/installation.md](docs/installation.md) | install, requirements, permissions, first run |
| [docs/building.md](docs/building.md) | build, sign and verify from source |
| [docs/architecture.md](docs/architecture.md) | modules, data flow, non-negotiable rules |
| [docs/source-map.md](docs/source-map.md) | the code map: every folder and its entry point |
| [docs/releases.md](docs/releases.md) | versions, checksums, how a release is cut |
| [docs/branches.md](docs/branches.md) | branch and tag policy |
| [docs/faq.md](docs/faq.md) | download, install, build and behaviour questions |
| [docs/verification.md](docs/verification.md) | the verification record and file checksums |
| [examples/temp-mail/](examples/temp-mail/README.md) | an app built with the builder: the signed APK, the design, the pictures, and what was checked |
| [CHANGELOG.md](CHANGELOG.md) | release history |
| [android/BUILD.md](android/BUILD.md) | the on-device builder, step by step |
| [docs/README.ar.md](docs/README.ar.md) | الواجهة العربية للتوثيق |

## FAQ

**Does it really build an APK on the phone?**
Yes — in a separate `:builder` process, and the result is re-read and signature-checked before the
build is reported as done.

**Does it need the internet?**
No. Design, preview and build work offline. The network is used only when you send a request to your
own assistant endpoint.

**Which Android versions?**
Android 10 (API 29) and newer; `targetSdk 36`.

**Can I update over an installed build?**
Yes, when the signing key matches. No key is kept in this repository, so a build made elsewhere will
not update over yours.

**Are the screenshots real?**
They are renders of the app's own Compose tree at real device resolutions, produced by the app's
screenshot tests — not drawings. A device capture, which alone can show touch and animation, has not
been taken yet. See [Screenshots](#screenshots).

More: [docs/faq.md](docs/faq.md).

## Contributing

Read [CONTRIBUTING.md](CONTRIBUTING.md) and the [code of conduct](CODE_OF_CONDUCT.md). The rule that
matters most: **say what you did not test.** An untested item is stated, never hidden, never claimed
as working.

```bash
git checkout -b fix/short-description
./scripts/verify.sh --with-tests
```

`main` is protected: no force push, no deletion, a pull request is required, and `build`, `docs` and
`analyze (java-kotlin)` must pass before a merge.

## Security

Report vulnerabilities privately — never in a public issue. Address and process:
[SECURITY.md](SECURITY.md). No keys, passwords or signing files live in this repository, its history
or its documentation; secret scanning and push protection are enabled, and CI fails on a key-shaped
string.

## Contributors

Bannaa Studio is built and maintained by **Abu Mohammad Mustafa** (أبو محمد مصطفى).

<a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/graphs/contributors">
  <img alt="Contributors" src="https://img.shields.io/github/contributors/write2mustaf-cpu/bannaa-studio-v2?style=flat-square">
</a>

Contributions are welcome — [CONTRIBUTING.md](CONTRIBUTING.md) says what a change has to bring with
it: a test, or a plain statement that it was not tested.

## License

MIT — see [LICENSE](LICENSE). Third-party notices: [NOTICE](NOTICE).

## Official Links & Support

**Developer: Abu Mohammad Mustafa — أبو محمد مصطفى**

| Channel | Link |
|---|---|
| 📧 Email | [mwings740@gmail.com](mailto:mwings740@gmail.com) |
| 📣 Official updates channel | [t.me/SourceForging](https://t.me/SourceForging) |
| 💬 Telegram channel | [t.me/+SiOMr4JAU8thZDFk](https://t.me/+SiOMr4JAU8thZDFk) |
| 🛟 Support group | [t.me/+ZXt8aHvs5ok2ZjM0](https://t.me/+ZXt8aHvs5ok2ZjM0) |
| 📘 Facebook | [Project page](https://www.facebook.com/share/1DuqpyXuTa/) |
| 💳 Sham Cash | `963793dbb5e910b81683981b2c8fd9f6` |

Issues about the repository belong in
[the issue tracker](https://github.com/write2mustaf-cpu/bannaa-studio-v2/issues); questions about the
app belong in the support group above.

---

<div dir="rtl">

## العربية

**بنّاء ستوديو** استوديو تصميم كامل يعمل على الهاتف: ترسم شاشات Material 3 Expressive بإيماءات
الإصبع، تعاينها كما ستظهر على الجهاز، ثم تبني منها **APK موقّعًا** من داخل التطبيق نفسه — بلا
حاسوب، وبلا خدمة بناء، وبلا اتصال بالشبكة.

الوثائق العربية الكاملة: [docs/README.ar.md](docs/README.ar.md)

| الوجهة | الرابط |
|---|---|
| التنزيل | [أحدث إصدار](https://github.com/write2mustaf-cpu/bannaa-studio-v2/releases/latest) |
| المميزات | [docs/features.md](docs/features.md) |
| الاستخدام | [docs/usage.md](docs/usage.md) |
| الصور | [docs/screenshots.md](docs/screenshots.md) |
| خطة الطريق | [docs/roadmap.md](docs/roadmap.md) |
| التركيب | [docs/installation.md](docs/installation.md) |
| البناء من المصدر | [docs/building.md](docs/building.md) |
| المعمارية | [docs/architecture.md](docs/architecture.md) |
| الأسئلة الشائعة | [docs/faq.md](docs/faq.md) |
| الأمان | [SECURITY.md](SECURITY.md) |
| المساهمة | [CONTRIBUTING.md](CONTRIBUTING.md) |

</div>

<p align="center">
  <sub>Bannaa Studio · بنّاء ستوديو — MIT · made for the phone, on the phone.</sub>
</p>

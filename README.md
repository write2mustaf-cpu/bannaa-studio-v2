<p align="center">
  <img src="assets/branding/banner.png" alt="Bannaa Studio — بنّاء ستوديو" width="100%">
</p>

<h1 align="center">Bannaa Studio · بنّاء ستوديو</h1>

<p align="center">
  <b>A native Android studio for Material 3 Expressive screens.</b><br>
  Design on the phone, preview the result, and build a signed APK on the phone —<br>
  no WebView, no web files, no network.
</p>

<p align="center">
  <a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/actions/workflows/ci.yml">
    <img alt="CI" src="https://github.com/write2mustaf-cpu/bannaa-studio-v2/actions/workflows/ci.yml/badge.svg">
  </a>
  <img alt="Version" src="https://img.shields.io/badge/version-1.17.0-6750A4?style=flat-square">
  <img alt="Android" src="https://img.shields.io/badge/Android-10%2B%20(API%2029)-3DDC84?style=flat-square&logo=android&logoColor=white">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.2.21-7F52FF?style=flat-square&logo=kotlin&logoColor=white">
  <img alt="Compose" src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white">
  <img alt="No WebView" src="https://img.shields.io/badge/WebView-none-critical?style=flat-square">
  <img alt="License" src="https://img.shields.io/badge/license-MIT-1E6B3A?style=flat-square">
  <a href="releases/latest"><img alt="Download the APK" src="https://img.shields.io/badge/download-APK-2E7D32?style=flat-square&logo=android&logoColor=white"></a>
</p>

<p align="center">
  <a href="#العربية">العربية</a> ·
  <a href="#english">English</a> ·
  <a href="#التنزيل">Download</a> ·
  <a href="#الوثائق--documentation">Docs</a> ·
  <a href="SECURITY.md">Security</a> ·
  <a href="CONTRIBUTING.md">Contributing</a> ·
  <a href="#official-links--support--روابطنا-والدعم">Support</a>
</p>

---

<div dir="rtl">

## العربية

### ما هو؟

**بنّاء ستوديو** استوديو تصميم كامل يعمل على الهاتف: ترسم شاشات Material 3 Expressive بإيماءات
الإصبع، تعاينها كما ستظهر على الجهاز، ثم تبني منها **APK موقّعًا** من داخل التطبيق نفسه — بلا
حاسوب، وبلا خدمة بناء، وبلا اتصال بالشبكة.

مكتوب بـ Kotlin وJetpack Compose، ومعرّف الحزمة `ai.m3ecanvas.app`، و`minSdk 29` (أندرويد 10)،
و`targetSdk 36`.

### لماذا هو مختلف

| القاعدة | ماذا تعني |
|---|---|
| **أصلي ١٠٠٪** | لا WebView، ولا ملفات HTML، ولا شاشة تُرسم في متصفح. كل بكسل بـ Compose. |
| **يعمل بلا شبكة** | التصميم والمعاينة والبناء لا تحتاج إنترنت. الشبكة للمساعد فقط، حين تضغط إرسال. |
| **يبني نفسه بنفسه** | باني الـ APK داخل التطبيق: XML ثنائي، وجدول موارد، وأيقونة، وdex، وتوقيع apksig v2/v3. |
| **يثبت قبل أن يقول تم** | `ApkCheck` يقرأ الملف الناتج مرة أخرى ويتحقق من التوقيع قبل إعلان النجاح. |
| **لا حساب ولا تتبّع** | لا تسجيل، ولا تحليلات، ولا شيء يُرسل إلى أحد. |

### المميزات

* **المشاريع** — مصغّرات حيّة لكل مشروع، تُرسم بالمُصيِّر نفسه الذي يرسم اللوحة. ستة قوالب، كل
  واحد بلوحته الخاصة: قائمة قراءة، ميزانية، رحلات، سجل تمارين، عناية بالنبات، مؤونة.
  بحث، واستيراد وتصدير، وروابط.
* **المصمم** — شريط لوحات (المكوّنات، الإضافة، الطبقات، الثيم، المساعد، الخصائص)، وشريط أدوات،
  ولوحة إطارات هاتف 412×892 وإطارات مكتب، مع سحب وخطوط محاذاة ومقابض تحديد وأسهم إجراء.
  مفتّش خصائص بثلاثة تبويبات. من 840dp تصبح ثلاثة أعمدة.
* **المعاينة** — شاشة واحدة كبيرة، واللمس ينقلك بين الشاشات بانتقالاتها، والشاشات الطويلة تتمرّر،
  والمؤقتات تعدّ وتُوقف وتُصفَّر.
* **المساعد** — أي نقطة نهاية بشكل OpenAI بمفتاحك، محفوظ مشفّرًا AES-GCM في Android Keystore.
  يصوغ تصميمًا كاملًا أو يعدّل ما على الشاشة، ولا يُطبَّق الجواب إلا بعد أن تضغط «طبّق».
* **البناء** — عملية `:builder` منفصلة تجمع الـ APK داخل الجهاز، وتُسجّل كل خطوة، ويمكن إلغاؤها،
  ثم تثبّت الناتج أو تشاركه.
* **سبع لغات** — العربية، الإنجليزية، الروسية، الهندية، اليابانية، الكورية، الصينية المبسطة،
  مع واجهة RTL كاملة للعربية.

### التنزيل

| الملف | الحجم | البصمة SHA-256 |
|---|---|---|
| [`dist/bannaa-studio-1.17.0.apk`](dist/bannaa-studio-1.17.0.apk) | 8,894,522 بايت | `f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814` |
| [`dist/bannaa-studio-1.16.0.apk`](dist/bannaa-studio-1.16.0.apk) | 8,822,438 بايت | `2bc685e90234fd4bb8d9db50c09f6c25c28a705447a61ace2ebef2260b8a17c0` |

```bash
sha256sum bannaa-studio-1.17.0.apk
# f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814
```

> التحديث فوق نسخة مثبَّتة يعمل إن كان المفتاح نفسه. لا يوجد أي مفتاح توقيع في هذا المستودع.

### البناء من المصدر

تحتاج **JDK 17**، و**Android SDK** فيه `platforms;android-36` و`build-tools;36.0.0`.

```bash
export ANDROID_HOME=$HOME/android-sdk
cd android
./gradlew :app:testDebugUnitTest     # الاختبارات
./gradlew :app:assembleDebug         # APK للتجربة
./gradlew :app:assembleRelease       # R8 + تصغير الموارد، يوقّع إن وُجد keystore.properties
```

التوقيع: `android/keystore.properties` (متجاهَل من Git) أو متغيرات `M3E_KEYSTORE`،
`M3E_STORE_PASSWORD`، `M3E_KEY_PASSWORD`. بلا مفتاح، يُستخدم مفتاح التصحيح للتجربة فقط.

### التحقق بأمر واحد

```bash
./scripts/verify.sh                # الملفات والروابط والأسرار — بلا JDK
./scripts/verify.sh --with-tests   # ويضيف الاختبارات
```

يفحص أن ملفات التطبيق لم تتغيّر عن البصمات المسجّلة، وأن كل رابط محلي يصل إلى هدفه، وأنه لا يوجد
مفتاح مكتوب في الشجرة. الفحص نفسه يعمل في CI على كل طلب سحب.

### هيكل المستودع

```
bannaa-studio-v2/
├── android/                 التطبيق نفسه — لا يُعدَّل إلا بطلب صريح
│   ├── app/                 الواجهة، النموذج، وباني الـ APK
│   ├── runtime/             الشيفرة التي تُشحن داخل كل APK يبنيه التطبيق
│   ├── macrobenchmark/      قياس الإقلاع والملف الأساسي
│   └── BUILD.md             كيف يُبنى APK على الهاتف، خطوة بخطوة
├── dist/                    ملفات APK الجاهزة وبصماتها
├── assets/branding/         الشعار واللافتة وصورة المشاركة
├── docs/                    المعمارية، الإصدارات، الفروع، الأسئلة، التحقق
├── .github/                 الفحوص، Dependabot، CODEOWNERS، القوالب
├── SECURITY.md              سياسة الأمان والإبلاغ
├── CONTRIBUTING.md          كيف تساهم
├── SUPPORT.md               روابطنا والدعم
├── PARITY.md                بند بند: ما أُثبت أنه يعمل، وما لم يُختبر
└── LICENSE · NOTICE         رخصة MIT وإشعارات المصادر
```

خريطة الملفات التفصيلية (لكل مجلد ولكل ملف نقطة بداية): [docs/SOURCE-MAP.md](docs/SOURCE-MAP.md).

### الوثائق · Documentation

| الملف | ما فيه |
|---|---|
| [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) | الوحدات، مسار البيانات، قواعد لا تُخترق |
| [docs/SOURCE-MAP.md](docs/SOURCE-MAP.md) | خريطة الشيفرة: كل مجلد وما يبدأ منه |
| [docs/RELEASES.md](docs/RELEASES.md) | الإصدارات، البصمات، كيف يُصنع إصدار |
| [docs/BRANCHES.md](docs/BRANCHES.md) | سياسة الفروع والوسوم |
| [docs/FAQ.md](docs/FAQ.md) | أسئلة التنزيل والتركيب والبناء |
| [docs/VERIFICATION.md](docs/VERIFICATION.md) | سجل التحقق وبصمات الملفات |
| [CHANGELOG.md](CHANGELOG.md) | سجل الإصدارات بنصوص الالتزامات كما هي |
| [android/README.md](android/README.md) | خريطة الشيفرة بالتفصيل |
| [android/BUILD.md](android/BUILD.md) | كيف يُبنى APK داخل الجهاز |
| [PARITY.md](PARITY.md) | ما أُثبت أنه يعمل، وما لم يُختبر |

### الأمان

الثغرات تُبلَّغ سرًّا، لا في المشكلات العامة: [SECURITY.md](SECURITY.md). لا مفاتيح ولا كلمات
مرور في هذا المستودع، ولا في سجلاته، ولا في توثيقه.

### المساهمة

اقرأ [CONTRIBUTING.md](CONTRIBUTING.md) و[قواعد السلوك](CODE_OF_CONDUCT.md). أهم بند فيه:
**قل ما لم تختبره.** البند غير المُختبَر يُذكر، ولا يُخفى.

### المصدر والتاريخ

هذا المستودع نسخة مستقلة من مشروع بنّاء ستوديو، أُنشئت للحفاظ على التطبيق وتطويره. المستودع
الأصلي محفوظ كما هو ولا تُكتب فيه أي عملية من هنا.

### الرخصة

MIT — انظر [LICENSE](LICENSE) و[NOTICE](NOTICE).

</div>

---

## English

### What it is

**Bannaa Studio** is a complete design studio that runs on the phone: draw Material 3 Expressive
screens with your finger, preview them exactly as they will look, then build a **signed APK** from
inside the app itself — no computer, no build server, no network.

Kotlin and Jetpack Compose, package `ai.m3ecanvas.app`, `minSdk 29` (Android 10), `targetSdk 36`.

### Why it is different

| Rule | What it means |
|---|---|
| **100% native** | No WebView, no HTML files, no screen drawn in a browser. Every pixel is Compose. |
| **Works offline** | Design, preview and build need no network. The network is for the assistant only, when you press send. |
| **It builds itself** | An in-app APK builder: binary XML, resource table, icon, dex, apksig v2/v3 signing. |
| **It proves the build** | `ApkCheck` re-reads the produced APK and verifies the signature before reporting success. |
| **No account, no tracking** | No sign-up, no analytics, nothing sent anywhere. |

### Features

* **Projects** — live thumbnails drawn by the same renderer as the canvas. Six templates, each in
  its own palette: reading list, budget, trips, workout log, plant care, pantry. Search, import and
  export, links.
* **Designer** — a rail of panels (parts, add, layers, theme, assistant, properties), a tool strip,
  a canvas of 412×892 phone frames and desktop frames with drag, alignment guides, selection grips
  and dashed action arrows, plus a properties inspector with three tabs. From 840dp the rail, canvas
  and panel stand as three columns.
* **Preview** — one screen large, taps move between screens with their transitions, long screens
  scroll, timers count down and can be paused and reset.
* **Assistant** — any OpenAI-shaped endpoint with your own key, stored AES-GCM encrypted in the
  Android keystore. It drafts a whole design or edits the one on screen; the answer is applied only
  after you press apply.
* **Build** — a separate `:builder` process assembles the APK in-process: binary XML, resource table,
  icon, the runtime dex, apksig v2/v3 signing, then reads the file back before calling the build
  done. Logs every step, can be cancelled, installs or shares the result.
* **Seven languages** — Arabic, English, Russian, Hindi, Japanese, Korean and Simplified Chinese,
  with a fully right-to-left interface for Arabic.

### Download

| File | Size | SHA-256 |
|---|---|---|
| [`dist/bannaa-studio-1.17.0.apk`](dist/bannaa-studio-1.17.0.apk) | 8,894,522 bytes | `f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814` |
| [`dist/bannaa-studio-1.16.0.apk`](dist/bannaa-studio-1.16.0.apk) | 8,822,438 bytes | `2bc685e90234fd4bb8d9db50c09f6c25c28a705447a61ace2ebef2260b8a17c0` |

```bash
sha256sum bannaa-studio-1.17.0.apk
# f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814
```

> Updating over an installed copy works when the signing key matches. No signing key is stored in
> this repository.

### Build from source

You need **JDK 17** and an **Android SDK** with `platforms;android-36` and `build-tools;36.0.0`.

```bash
export ANDROID_HOME=$HOME/android-sdk
cd android
./gradlew :app:testDebugUnitTest     # tests
./gradlew :app:assembleDebug         # a debug APK
./gradlew :app:assembleRelease       # R8 + shrunk resources, signed if keystore.properties exists
```

Signing: `android/keystore.properties` (git-ignored) or `M3E_KEYSTORE`, `M3E_STORE_PASSWORD`,
`M3E_KEY_PASSWORD`. Without a key the debug key is used, for testing only.

### Verify in one command

```bash
./scripts/verify.sh                # files, links and secrets — no JDK needed
./scripts/verify.sh --with-tests   # and the unit suite
```

It checks that the app files still match the recorded checksums, that every relative link resolves,
and that no key is written into the tree. The same check runs in CI on every pull request.

### Repository layout

```
bannaa-studio-v2/
├── android/                 the app itself — only changed on explicit request
│   ├── app/                 UI, model, and the APK builder
│   ├── runtime/             the code shipped inside every APK the studio builds
│   ├── macrobenchmark/      startup and baseline-profile measurement
│   └── BUILD.md             how an APK is built on the phone, step by step
├── dist/                    ready-made APK files and their checksums
├── assets/branding/         logo, banner, social preview
├── docs/                    architecture, releases, branches, FAQ, verification
├── .github/                 workflows, Dependabot, CODEOWNERS, templates
├── SECURITY.md              security policy and reporting
├── CONTRIBUTING.md          how to contribute
├── SUPPORT.md               official links and support
├── PARITY.md                item by item: what is proven, what is untested
└── LICENSE · NOTICE         MIT licence and source notices
```

The detailed file map — every folder and where to start reading — is in
[docs/SOURCE-MAP.md](docs/SOURCE-MAP.md).

### Documentation

| File | What is in it |
|---|---|
| [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) | modules, data flow, non-negotiable rules |
| [docs/SOURCE-MAP.md](docs/SOURCE-MAP.md) | the code map: every folder and its entry point |
| [docs/RELEASES.md](docs/RELEASES.md) | versions, checksums, how a release is cut |
| [docs/BRANCHES.md](docs/BRANCHES.md) | branch and tag policy |
| [docs/FAQ.md](docs/FAQ.md) | download, install and build questions |
| [docs/VERIFICATION.md](docs/VERIFICATION.md) | verification record and file checksums |
| [CHANGELOG.md](CHANGELOG.md) | release history, quoting the commit subjects unchanged |
| [android/README.md](android/README.md) | the detailed source map |
| [android/BUILD.md](android/BUILD.md) | how an APK is built on the device |
| [PARITY.md](PARITY.md) | what is proven and what is untested |

### Security

Report vulnerabilities privately, never in a public issue: [SECURITY.md](SECURITY.md). No keys or
passwords live in this repository, its history, or its documentation.

### Contributing

Read [CONTRIBUTING.md](CONTRIBUTING.md) and the [code of conduct](CODE_OF_CONDUCT.md). The most
important rule there: **say what you did not test.** An untested item is stated, never hidden.

### Provenance

This repository is an independent copy of the Bannaa Studio project, created to preserve and develop
the app. The original repository is kept exactly as it was; nothing here writes to it.

### Licence

MIT — see [LICENSE](LICENSE) and [NOTICE](NOTICE).

---

## Official Links & Support — روابطنا والدعم

<div dir="rtl">

**المطوّر: أبو محمد مصطفى**

| القناة | الرابط |
|---|---|
| 📧 البريد الإلكتروني | [mwings740@gmail.com](mailto:mwings740@gmail.com) |
| 📣 قناة التحديثات الرسمية | [t.me/SourceForging](https://t.me/SourceForging) |
| 💬 قناة تيليجرام | [t.me/+SiOMr4JAU8thZDFk](https://t.me/+SiOMr4JAU8thZDFk) |
| 🛟 مجموعة الدعم | [t.me/+ZXt8aHvs5ok2ZjM0](https://t.me/+ZXt8aHvs5ok2ZjM0) |
| 📘 فيسبوك | [صفحة المشروع](https://www.facebook.com/share/1DuqpyXuTa/) |
| 💳 شام كاش | `963793dbb5e910b81683981b2c8fd9f6` |

</div>

**Developer: Abu Mohammad Mustafa (أبو محمد مصطفى)**

| Channel | Link |
|---|---|
| 📧 Email | [mwings740@gmail.com](mailto:mwings740@gmail.com) |
| 📣 Official updates channel | [t.me/SourceForging](https://t.me/SourceForging) |
| 💬 Telegram channel | [t.me/+SiOMr4JAU8thZDFk](https://t.me/+SiOMr4JAU8thZDFk) |
| 🛟 Support group | [t.me/+ZXt8aHvs5ok2ZjM0](https://t.me/+ZXt8aHvs5ok2ZjM0) |
| 📘 Facebook | [Project page](https://www.facebook.com/share/1DuqpyXuTa/) |
| 💳 Sham Cash | `963793dbb5e910b81683981b2c8fd9f6` |

<p align="center">
  <sub>Bannaa Studio · بنّاء ستوديو — MIT · made for the phone, on the phone.</sub>
</p>

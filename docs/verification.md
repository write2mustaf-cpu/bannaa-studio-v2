# سجل التحقق · Verification record

<div dir="rtl">

## ما هذا الملف

سجل لما نُفِّذ فعلًا عند إنشاء هذه النسخة المستقلة، بأرقامه ونتائجه، وبما لم يُنفَّذ بعد. القاعدة
هنا: لا يُكتب «نجح» لشيء لم يُشغَّل.

## 1. المصدر

| الحقل | القيمة |
|---|---|
| المستودع | `write2mustaf-cpu/bannaa-studio` |
| الفرع | `main` |
| الالتزام | `3a0f609d5631f92aafc823d7efe0f898a9071256` |
| الوسم | `v1.17.0` |
| التاريخ | 2026-12-31 |

قُرئ المصدر للقراءة فقط: استُنسخ نسخة مرآة كاملة (`git clone --mirror`) ونسخة عمل منفصلة، ولم
تُنفَّذ فيه أي عملية كتابة.

## 2. تطابق الملفات — SHA-256

قُورنت بصمات كل ملفات التطبيق بين المصدر والنسخة:

```
git ls-files android dist | sort | xargs sha256sum
```

| النتيجة | القيمة |
|---|---|
| ملفات مقارَنة | **257** |
| ملفات مختلفة | **0** |
| ملفات ناقصة | **0** |
| ملفات زائدة داخل `android/` و`dist/` | **0** |

الملفات نفسها محفوظة في هذا المستودع لتُعاد المقارنة في أي وقت:

```bash
sha256sum -c docs/verification/app-files.sha256   # 254 ملفًا داخل android/
sha256sum -c docs/verification/artifacts.sha256   # dist/ — الـ APK وصفحة التنزيل
```

## 3. الاختبارات — نُفِّذت فعلًا

```
cd android
./gradlew :app:testDebugUnitTest
```

| النتيجة | القيمة |
|---|---|
| الاختبارات | **324** |
| الفشل | **0** |
| الأخطاء | **0** |
| المتخطّاة | 27 |
| أصناف الاختبار | 63 |
| الزمن | 1m 18s (بعد تنزيل الاعتماديات) |
| الحالة | `BUILD SUCCESSFUL` |

> ملاحظة صادقة: المحاولة الأولى فشلت قبل تشغيل أي اختبار، لأن Robolectric لم يستطع تنزيل
> `android-all-instrumented` من Maven في بيئة البناء (انقطاع في التنزيل). بعد التحقق من سلامة
> الملفين المنزَّلين بمقارنة SHA-512، نجحت إعادة التشغيل كاملة. العطل كان في الشبكة لا في الشيفرة.

## 4. البناء — نُفِّذ فعلًا

```
./gradlew :app:assembleDebug
```

| النتيجة | القيمة |
|---|---|
| الحالة | `BUILD SUCCESSFUL` in 1m 41s |
| الحجم | 75,581,560 بايت (تصحيح غير مصغَّر — المتوقع) |
| `aapt2 dump badging` | `ai.m3ecanvas.app.debug` · versionCode 29 · versionName 1.17.0 · minSdk 29 · targetSdk 36 · compileSdk 36 |
| المدخلات الإلزامية | `AndroidManifest.xml` · `classes.dex` · `resources.arsc` — موجودة |

لم يُبنَ إصدار `release` موقّع: مفتاح المتجر غير موجود في بيئة البناء، ولا يجوز اختراعه.

## 4ب. لقطات الشاشة — رُسمت فعلًا

```
./gradlew :app:testDebugUnitTest -Dm3e.shots=/tmp/shots \
  --tests 'ai.m3ecanvas.StoreShots*' --tests 'ai.m3ecanvas.PanelShotsTests'
```

| النتيجة | القيمة |
|---|---|
| الحالة | `BUILD SUCCESSFUL` in 31s |
| الملفات | 26 ملف PNG |
| الدقّات | 1236×2196 (هاتف 412dp) · 824×1784 (داكن) · 640×1280 (320dp) · 2520×4482 (تابلت 840dp) |
| مصدر البكسل | شجرة Compose التي يشغّلها التطبيق، مرسومة إلى bitmap بـ `View.draw` |
| ما لم يُختبر | سلوك العتاد: اللمس، الحركة، لوحة المفاتيح — يحتاج جهازًا |

التابلت صُغِّر إلى 50% لتخفيف المستودع. الملفات في `assets/screenshots/`.

والسير نفسه جُرِّب على GitHub: التشغيل
[52978302196](https://github.com/write2mustaf-cpu/bannaa-studio-v2/actions/runs/52978302196)
انتهى `success`، والحزمة `screenshots-phone` حجمها 1.78 ميغابايت وفيها 12 ملفًا، وأحجام الملفات
بالبايت مطابقة للرسم المحلي.

## 4ج. تطبيق مبني بالباني — نُفِّذ فعلًا

مثال `examples/temp-mail/`: تصميم من ثلاث شاشات أخرجه محرّك البناء في التطبيق كـ APK موقّع.
البناء جرى في نسخة مؤقّتة من `android/` (سكربت `scripts/build-example.sh`)، وشجرة التطبيق هنا لم
تُمسّ.

```
./scripts/build-example.sh
```

| الفحص | الأداة | النتيجة |
|---|---|---|
| الحزمة | `aapt2 dump badging` | `ai.m3ecanvas.tempmail` · `1.0` (1) · `Temp Mail` · minSdk 29 · targetSdk 36 |
| الموارد | `aapt2 dump resources` | `string/app_name` و`mipmap/ic_launcher` فقط |
| التوقيع | `apksigner verify -v --print-certs` | `Verifies` · v3 · `CN=Temp Mail, O=Bannaa Studio` |
| المحاذاة | `zipalign -c -v 4` | `Verification successful` |
| الأرشيف | `zipfile` | 6 مدخلات · `classes.dex` 646 KB · لا تصميم مقروء داخل الحزمة |
| الاختباران | `TempMailBuildTest` + `TempMailShotsTest` | `BUILD SUCCESSFUL` · توقيع متحقَّق · ختم AES-256-GCM + HKDF-SHA256 يُفتح · 3 شاشات مرسومة |
| التكرار | بناءان متتاليان | `design.json` والصور بنفس البصمات · الـ APK يختلف لأن المفتاح يُولَّد لكل بناء |

ما لم يُختبر: تثبيت الحزمة على هاتف وتشغيلها — لا جهاز ولا محاكي في هذه البيئة. الحزمة
متحقَّق منها بالأدوات، لا مُشغَّلة.

## 5. الروابط والتوثيق

| النتيجة | القيمة |
|---|---|
| ملفات Markdown | 28 |
| روابط محلية مفحوصة | 288 (منها 26 صورة) |
| روابط خارجية | 58 |
| روابط محلية مكسورة | **0** |

الأداة تفكّ الروابط النسبية من مكان كل ملف، وتتحقق من وجود الملف الهدف، ومن وجود العنوان داخل
الملف الهدف (`#anchor`).

## 6. الأسرار

| الفحص | النتيجة |
|---|---|
| أنماط مفاتيح (`ghp_`, `github_pat_`, `ghu_`, `AKIA`, `AIza`, `sk-`, مفاتيح خاصة PEM, `xox*-`) | لا شيء |
| ملفات توقيع (`*.jks`, `*.keystore`, `keystore.properties`) | غير متتبَّعة |
| `.gitignore` | يغطي `android/keystore.properties` و`*.jks` و`*.keystore` و`*.p12` و`*.pfx` |
| كلمات المرور في الاختبارات | `secret123` في اختبارات فقط — كلمة اختبار لا سرّ |

## 7. حالة البنود التي تحتاج خدمة أو مفتاحًا

تُذكر كما هي، ولا يُدّعى ما لم يُنفَّذ:

| البند | الحالة |
|---|---|
| المستودع على GitHub | أُنشئ: `write2mustaf-cpu/bannaa-studio-v2` (2026-12-31) |
| حماية `main` وإعدادات المستودع | طُبِّقت عبر `scripts/setup-repo-settings.sh` — كل خطواته نجحت |
| Secret scanning وPush Protection | مُفعَّلتان على المستودع |
| Dependabot alerts + الإصلاح التلقائي | مُفعَّلان |
| الإبلاغ الخاص عن الثغرات | مُفعَّل |
| تشغيل GitHub Actions (CI، CodeQL، Dependency review) | الملفات مرفوعة؛ النتيجة تُقرأ من صفحة Actions بعد أول تشغيل، ولا تُعلَن قبل ذلك |
| بناء `release` موقّع | لا مفتاح توقيع في بيئة البناء |
| لقطات شاشة للتطبيق | لا توجد لقطات في المصدر، ولم تُختلق. الشعار المرسوم مشتق من أيقونة التطبيق الحقيقية |

## 8. إعادة التنفيذ

```bash
git clone https://github.com/write2mustaf-cpu/bannaa-studio-v2.git
cd bannaa-studio-v2
sha256sum -c docs/verification/app-files.sha256
cd android && ./gradlew :app:testDebugUnitTest && ./gradlew :app:assembleDebug
```

</div>

---

## English

### What this file is

A record of what was actually executed when this independent copy was created, with numbers and
results, and of what has not been run yet. The rule: nothing is called "passed" unless it ran.

### 1. Source

| Field | Value |
|---|---|
| Repository | `write2mustaf-cpu/bannaa-studio` |
| Branch | `main` |
| Commit | `3a0f609d5631f92aafc823d7efe0f898a9071256` |
| Tag | `v1.17.0` |
| Date | 2026-12-31 |

The source was read only: a full mirror clone and a separate working copy were made, and no write
operation was performed on it.

### 2. File equality — SHA-256

Every app file was hashed on both sides and compared
(`git ls-files android dist | sort | xargs sha256sum`).

| Result | Value |
|---|---|
| Files compared | **257** |
| Different | **0** |
| Missing | **0** |
| Extra inside `android/` and `dist/` | **0** |

The hashes are stored in this repository so the comparison can be repeated at any time:

```bash
sha256sum -c docs/verification/app-files.sha256   # 254 files under android/
sha256sum -c docs/verification/artifacts.sha256   # dist/ — the APKs and the download page
```

### 3. Tests — actually run

| Result | Value |
|---|---|
| Tests | **324** |
| Failures | **0** |
| Errors | **0** |
| Skipped | 27 |
| Test classes | 63 |
| Time | 1m 18s after dependency download |
| Status | `BUILD SUCCESSFUL` |

> Honest note: the first attempt failed before any test ran, because Robolectric could not download
> `android-all-instrumented` from Maven in the build environment (a truncated transfer). After
> verifying both downloaded jars against their SHA-512, the rerun passed completely. The fault was in
> the network, not in the code.

### 4. Build — actually run

| Result | Value |
|---|---|
| Status | `BUILD SUCCESSFUL` in 1m 41s |
| Size | 75,581,560 bytes (unshrunk debug — expected) |
| `aapt2 dump badging` | `ai.m3ecanvas.app.debug` · versionCode 29 · versionName 1.17.0 · minSdk 29 · targetSdk 36 · compileSdk 36 |
| Required entries | `AndroidManifest.xml` · `classes.dex` · `resources.arsc` — present |

A signed `release` build was **not** produced: the store key is not present in the build
environment, and inventing one is not acceptable.

### 4b. Screenshots — actually rendered

```
./gradlew :app:testDebugUnitTest -Dm3e.shots=/tmp/shots \
  --tests 'ai.m3ecanvas.StoreShots*' --tests 'ai.m3ecanvas.PanelShotsTests'
```

| Result | Value |
|---|---|
| Status | `BUILD SUCCESSFUL` in 31s |
| Files | 26 PNG files |
| Resolutions | 1236×2196 (412dp phone) · 824×1784 (dark) · 640×1280 (320dp) · 2520×4482 (840dp tablet) |
| Pixel source | the app's Compose tree, drawn into a bitmap with `View.draw` |
| Not tested | hardware behaviour: touch, animation, keyboard — needs a device |

Tablet renders were scaled to 50% to keep the repository light. Files live in `assets/screenshots/`.

The workflow itself was exercised on GitHub: run
[52978302196](https://github.com/write2mustaf-cpu/bannaa-studio-v2/actions/runs/52978302196)
finished `success`, artifact `screenshots-phone` is 1.78 MB with 12 files, and the per-file byte
sizes match the local render exactly.

### 5. Links and documentation

| Result | Value |
|---|---|
| Markdown files | 28 |
| Local links checked | 288 (26 of them images) |
| External links | 58 |
| Broken local links | **0** |

The checker resolves relative links from each file's own location, checks the target exists, and
checks that `#anchor` targets exist as headings in the target file.

### 6. Secrets

| Check | Result |
|---|---|
| Key patterns (`ghp_`, `github_pat_`, `ghu_`, `AKIA`, `AIza`, `sk-`, PEM private keys, `xox*-`) | none |
| Signing files (`*.jks`, `*.keystore`, `keystore.properties`) | not tracked |
| `.gitignore` | covers `android/keystore.properties`, `*.jks`, `*.keystore`, `*.p12`, `*.pfx` |
| Passwords in tests | `secret123` in tests only — a test value, not a secret |

### 7. Items that need a service or a key

Stated as they are; nothing is claimed that was not done:

| Item | State |
|---|---|
| The repository on GitHub | created: `write2mustaf-cpu/bannaa-studio-v2` (2026-12-31) |
| `main` protection and repository settings | applied by `scripts/setup-repo-settings.sh`; every step reported ok |
| Secret scanning and push protection | enabled on the repository |
| Dependabot alerts and automated fixes | enabled |
| Private vulnerability reporting | enabled |
| GitHub Actions runs (CI, CodeQL, dependency review) | the files are pushed; results are read from the Actions page after the first run and are not claimed before that |
| Signed `release` build | no signing key in the build environment |
| App screenshots | none exist in the source, and none were invented; the drawn logo is derived from the app's real launcher icon |

### 8. Reproduce

```bash
git clone https://github.com/write2mustaf-cpu/bannaa-studio-v2.git
cd bannaa-studio-v2
sha256sum -c docs/verification/app-files.sha256
cd android && ./gradlew :app:testDebugUnitTest && ./gradlew :app:assembleDebug
```

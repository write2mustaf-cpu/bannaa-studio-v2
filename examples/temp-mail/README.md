# Temp Mail — تطبيق بُني داخل بنّاء ستوديو · An app built with the builder

<div dir="rtl">

## ما هذا؟

تصميم تطبيق بريد مؤقت، من ثلاث شاشات، صُنع **داخل بنّاء ستوديو نفسه** ثم أخرجه محرّك البناء
الموجود في التطبيق كـ APK موقّع. الغرض منه أن يكون مثالًا حيًّا على أن ما يصمّمه المستخدم في
التطبيق يخرج تطبيقًا يعمل، لا صورة.

| الشاشة | ما فيها |
|---|---|
| صندوق الوارد | شريط علوي، بطاقة العنوان مع المؤقّت، ثلاثة رسائل، زر «New address»، شريط تنقّل سفلي |
| الرسالة | شريط علوي بزر رجوع وحذف، المرسِل، نصّ الرسالة، بطاقة الرمز 481 902، زر رجوع |
| العنوان | حقل العنوان مع زر نسخ، المؤقّت، زرّا إيقاف/تجديد، «Show the address»، ثلاث نقاط شرح |

**ما لا يفعله، وقيل صراحةً:** التطبيق المُصدَّر يرسم تصميمًا ويتّبع أسهمه. لا يفتح اتصال شبكة،
ولا يجلب بريدًا، ولا ينشئ صندوقًا حقيقيًا. الرسائل في الصندوق بيانات مثال، والمؤقّت يُعرض ولا
يُحتسب من خادم. من أراد بريدًا مؤقتًا حقيقيًا فمكانه خدمة بريد، لا مصمّم واجهات. هذا الملف يوثّق
ما جرى فعلًا، لا ما يُتمنّى.

## الملفات

| الملف | الحجم | البصمة SHA-256 |
|---|---|---|
| `temp-mail.apk` | 283,034 بايت | `fd73b7c18d9e63fdaedaa7dd9707a8019deb9e9f151904c1ec88af2773e734ba` |
| `design.json` | 13,460 بايت | `d17040bd91807aa00c6a47eb8a43657a9c05977ff17437c1bfc993235f0ac8bc` |
| `temp-mail-studio-project.zip` | 10,567 بايت | `c08c3e2063db09db8c5aa2aa4ed14a76d20c1d644ba4d70cac5180be0f03a18e` |
| `screens/1-inbox.png` | 162,366 بايت | `7e8c6993d73cefb7f97c87f9870eb0330162fb8d48802fd08173c5620536db18` |
| `screens/2-message.png` | 112,901 بايت | `3997eeaa3d229890ae7b47c262ff62db85b4d10cc8e468771d64dbae1384f62d` |
| `screens/3-address.png` | 163,827 بايت | `966899a4b91c185415433d73fdca8cbd25e362d9f0e21045f7cf66cc6c0e29ec` |

`screens/` صور التصميم كما يرسمه المعاين داخل التطبيق. لاحظ أن خطّ Robolectric البديل أعرض من
Roboto، فبعض الأسطر الطويلة تظهر بنقاط حذف في الصور؛ التصميم نفسه لم يُقصّ. هذا الأثر نفسه ظاهر
في معرض صور التطبيق في `assets/screenshots/`.

## كيف يُعاد بناؤه

```bash
export JAVA_HOME=/path/to/jdk17 ANDROID_HOME=/path/to/android-sdk
./scripts/build-example.sh
```

السكربت ينسخ `android/` إلى مجلد مؤقّت، يضيف ملفَّي `harness/` إلى مصادر الاختبار **في النسخة
المؤقتة**، يشغّل اختبارَي `TempMailBuildTest` و`TempMailShotsTest` هناك، ثم يعيد المخرجات إلى هذا
المجلد. شجرة التطبيق في المستودع لا تُمسّ: لا ملف يُضاف إليها ولا يُحذف منها.

`design.json` والصور تتكرّر بنفس البصمات في كل بناء. أما `temp-mail.apk` فيُوقَّع بمفتاح يُولَّد
لحظة البناء، فبصمته تختلف بين بناء وآخر وإن كان التصميم واحدًا.

## ما فُحص فعلًا

| الفحص | الأداة | النتيجة |
|---|---|---|
| بيانات الحزمة | `aapt2 dump badging` | `ai.m3ecanvas.tempmail`، الإصدار `1.0` (1)، الاسم `Temp Mail`، minSdk 29، targetSdk 36 |
| الموارد | `aapt2 dump resources` | `string/app_name` و`mipmap/ic_launcher` فقط — لا شيء آخر |
| التوقيع | `apksigner verify -v --print-certs` | `Verifies`، مخطط v3، `CN=Temp Mail, O=Bannaa Studio` |
| المحاذاة | `zipalign -c -v 4` | `Verification successful` |
| محتوى الأرشيف | `zipfile` | ستة مدخلات: البيان، الموارد، `classes.dex` (646 KB)، الأيقونة، `payload.bin`، `seal.json` |
| توقيع داخل الاختبار | `TempMailBuildTest` | التوقيع يُتحقّق، والختم يُفتح بـ AES-256-GCM + HKDF-SHA256 ويعود تصميمًا بثلاث شاشات |
| التصميم | `TempMailShotsTest` | الشاشات الثلاث تُرسم، والتنقّل بينها يعمل بالضغط على العناصر |

## كيف تفتح التصميم أو تثبّت التطبيق

- **افتح التصميم:** `design.json` مشروع بنّاء ستوديو. استورده من شاشة المشاريع، أو فُكّ ضغط
  `temp-mail-studio-project.zip` لتحصل على مشروع Android Studio جاهز بالشيفرة المولَّدة.
- **ثبّت التطبيق:** `adb install temp-mail.apk`، أو انقل الملف إلى الهاتف واسمح بالتثبيت من مصدر
  غير معروف. يعمل على Android 10 (API 29) وما فوق.
- المفتاح مولَّد لهذا البناء فقط: هذا ملف للتجربة، لا نسخة متجر.

</div>

---

## What this is

A three-screen disposable-mailbox design, made **inside Bannaa Studio itself** and exported as a
signed APK by the app's own build engine. It exists to show that what you design in the app leaves
the app as something that runs, not as a picture.

| Screen | What is on it |
|---|---|
| Inbox | top bar, address card with the expiry, three messages, "New address" button, bottom navigation |
| Message | top bar with back and delete, sender, body, the 481 902 code card, back button |
| Address | address field with copy, expiry, pause and renew buttons, "Show the address", three notes |

**What it does not do, said plainly:** an exported design draws itself and follows its arrows. It
opens no network connection, fetches no mail, and holds no real mailbox. The messages are sample
data and the timer is drawn, not counted by a server. A real temporary mailbox is a mail service,
not a screen designer. This page documents what happened, not what would be nice.

## Files

| File | Size | SHA-256 |
|---|---|---|
| `temp-mail.apk` | 283,034 bytes | `fd73b7c18d9e63fdaedaa7dd9707a8019deb9e9f151904c1ec88af2773e734ba` |
| `design.json` | 13,460 bytes | `d17040bd91807aa00c6a47eb8a43657a9c05977ff17437c1bfc993235f0ac8bc` |
| `temp-mail-studio-project.zip` | 10,567 bytes | `c08c3e2063db09db8c5aa2aa4ed14a76d20c1d644ba4d70cac5180be0f03a18e` |
| `screens/1-inbox.png` | 162,366 bytes | `7e8c6993d73cefb7f97c87f9870eb0330162fb8d48802fd08173c5620536db18` |
| `screens/2-message.png` | 112,901 bytes | `3997eeaa3d229890ae7b47c262ff62db85b4d10cc8e468771d64dbae1384f62d` |
| `screens/3-address.png` | 163,827 bytes | `966899a4b91c185415433d73fdca8cbd25e362d9f0e21045f7cf66cc6c0e29ec` |

`screens/` shows the design as the preview inside the app draws it. Robolectric's fallback font is
wider than Roboto, so a few long labels carry an ellipsis in the pictures; the design itself is not
truncated. The app's own gallery in `assets/screenshots/` shows the same artifact.

## Rebuilding

```bash
export JAVA_HOME=/path/to/jdk17 ANDROID_HOME=/path/to/android-sdk
./scripts/build-example.sh
```

The script copies `android/` to a scratch directory, adds the two files from `harness/` to the test
sources **of that copy**, runs `TempMailBuildTest` and `TempMailShotsTest` there, and copies the
results back here. The app tree in this repository is never touched: no file is added to it and
none is removed.

`design.json` and the pictures come out with the same hashes on every run. `temp-mail.apk` is signed
with a key generated at build time, so its hash changes between builds even though the design does
not.

## What was actually checked

| Check | Tool | Result |
|---|---|---|
| package identity | `aapt2 dump badging` | `ai.m3ecanvas.tempmail`, version `1.0` (1), label `Temp Mail`, minSdk 29, targetSdk 36 |
| resources | `aapt2 dump resources` | `string/app_name` and `mipmap/ic_launcher` only — nothing else |
| signature | `apksigner verify -v --print-certs` | `Verifies`, v3 scheme, `CN=Temp Mail, O=Bannaa Studio` |
| alignment | `zipalign -c -v 4` | `Verification successful` |
| archive contents | `zipfile` | six entries: manifest, resources, `classes.dex` (646 KB), icon, `payload.bin`, `seal.json` |
| signing inside the test | `TempMailBuildTest` | signature verifies; the seal opens with AES-256-GCM + HKDF-SHA256 and returns a three-screen design |
| the design | `TempMailShotsTest` | all three screens render, and tapping moves between them |

## Opening the design or installing the app

- **Open the design:** `design.json` is a Bannaa Studio project — import it from the projects
  screen. Or unzip `temp-mail-studio-project.zip` for a ready Android Studio project with the
  generated Compose source.
- **Install the app:** `adb install temp-mail.apk`, or copy it to the phone and allow install from
  unknown sources. It runs on Android 10 (API 29) and newer.
- The key is generated for that build only: this is a demo artifact, not a store release.

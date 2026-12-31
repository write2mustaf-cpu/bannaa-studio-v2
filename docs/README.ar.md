<div dir="rtl" align="center">

<img src="../assets/branding/banner.png" alt="بنّاء ستوديو" width="100%">

# بنّاء ستوديو

**استوديو تصميم أندرويد أصلي يبني ويوقّع ملفات APK بنفسه — على الهاتف.**

ارسم شاشات Material 3 Expressive، عاينها كما ستعمل، ثم أنتج APK موقّعًا<br>
بلا حاسوب، وبلا خدمة بناء، وبلا اتصال بالشبكة.

</div>

<div dir="rtl">

<p align="center">
  <a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/actions/workflows/ci.yml">
    <img alt="حالة البناء" src="https://github.com/write2mustaf-cpu/bannaa-studio-v2/actions/workflows/ci.yml/badge.svg?branch=main">
  </a>
  <a href="https://github.com/write2mustaf-cpu/bannaa-studio-v2/releases/latest">
    <img alt="أحدث إصدار" src="https://img.shields.io/github/v/release/write2mustaf-cpu/bannaa-studio-v2?style=flat-square&label=release">
  </a>
  <a href="../LICENSE">
    <img alt="الرخصة" src="https://img.shields.io/github/license/write2mustaf-cpu/bannaa-studio-v2?style=flat-square">
  </a>
  <img alt="أندرويد 10 فأحدث" src="https://img.shields.io/badge/Android-10%2B%20(API%2029)-3DDC84?style=flat-square&logo=android&logoColor=white">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.2.21-7F52FF?style=flat-square&logo=kotlin&logoColor=white">
  <img alt="بلا WebView" src="https://img.shields.io/badge/WebView-none-critical?style=flat-square">
</p>

## نظرة عامة

**بنّاء ستوديو** أداة تصميم كاملة تعيش على هاتف أندرويد: تبني شاشة بوضع العناصر على لوحة
412×892، تضبطها في مفتّش الخصائص، تعاينها بالمُصيِّر نفسه الذي يرسم اللوحة، ثم تصدّرها **APK
موقّعًا** يُجمَّع داخل التطبيق، على الجهاز، بلا شبكة.

اللافت ليس أنه يرسم مستطيلات، بل أن التطبيق يحتوي سلسلة بناء أندرويد صغيرة: يكتب XML ثنائيًا،
ويحزم جدول موارد، ويجمع `dex`، ويوقّع الأرشيف بـ `apksig` (v2/v3)، ثم **يقرأ الملف الذي أنتجه
مرة أخرى** ليثبت التوقيع قبل أن يقول إن البناء نجح.

| | |
|---|---|
| **معرّف الحزمة** | `ai.m3ecanvas.app` |
| **الإصدار** | 1.17.0 (versionCode 29) |
| **المنصّة** | أندرويد 10 فأحدث — `minSdk 29`، `targetSdk 36`، `compileSdk 36` |
| **مبني بـ** | Kotlin 2.2.21 · Jetpack Compose (BOM 2025.09.00) · Material 3 Expressive |
| **الوحدات** | `app` · `runtime` · `macrobenchmark` |
| **اللغات** | العربية، الإنجليزية، الروسية، الهندية، اليابانية، الكورية، الصينية المبسطة |
| **حجم التنزيل** | 8,894,522 بايت (1.17.0) |

## المميزات

| الميزة | ما تفعله |
|---|---|
| **مصمّم مرئي** | شريط لوحات (المكوّنات، الإضافة، الطبقات، الثيم، المساعد، الخصائص)، شريط أدوات، إطارات هاتف 412×892 وإطارات مكتب، سحب مع خطوط محاذاة ومقابض تحديد وأسهم إجراء. من 840dp تصبح ثلاثة أعمدة. |
| **مفتّش الخصائص** | ثلاثة تبويبات: الموضع والحجم، المظهر (هوامش، حشو، إطار، ظل، استدارة)، والخطوط. |
| **الطبقات** | بحث، شجرة، سحب لإعادة الترتيب، قفل، إعادة تسمية، تكرار. |
| **المعاينة** | شاشة كبيرة، اللمس ينقلك بالانتقالات التي رسمتها، الشاشات الطويلة تتمرّر، والمؤقتات تعمل. |
| **المشاريع** | مصغّرات حيّة يرسمها المُصيِّر نفسه، ستة قوالب لكل واحد لوحته، بحث، استيراد وتصدير، روابط. |
| **باني الـ APK** | XML ثنائي، جدول موارد، أيقونة، `dex` الخاص بوحدة `runtime`، توقيع `apksig` v2/v3، في عملية `:builder` منفصلة، مع سجل خطوة بخطوة وإمكانية الإلغاء ثم التركيب أو المشاركة. |
| **التحقق من البناء** | `ApkCheck` يقرأ الملف الناتج ويتحقق من التوقيع قبل إعلان النجاح. |
| **المساعد** | أي نقطة نهاية بشكل OpenAI بمفتاحك، مشفّر AES-GCM في Android Keystore، يصوغ تصميمًا أو يعدّل ما على الشاشة، ولا يُطبَّق شيء قبل ضغطك. |
| **سبع لغات** | ترجمة كاملة للواجهة مع تخطيط RTL كامل للعربية. |
| **لا حساب ولا تتبّع** | لا تسجيل، ولا تحليلات، ولا شيء يُرسل إلى أحد. الشبكة للمساعد فقط. |

## لقطات الشاشة

<table>
  <tr>
    <td align="center"><img src="../assets/screenshots/1-projects.png" width="180"><br><sub>المشاريع</sub></td>
    <td align="center"><img src="../assets/screenshots/2-designer.png" width="180"><br><sub>المصمم</sub></td>
    <td align="center"><img src="../assets/screenshots/4-inspector.png" width="180"><br><sub>المفتّش</sub></td>
    <td align="center"><img src="../assets/screenshots/7-build.png" width="180"><br><sub>البناء</sub></td>
  </tr>
</table>

**26 صورة** للواجهة الحقيقية، رسمتها اختبارات اللقطات في التطبيق نفسه من شجرة Compose التي يشغّلها
الـ APK، بدقّات أجهزة حقيقية — ليست رسومات يدوية. ما لا يُظهره الرسم: سلوك العتاد (اللمس، الحركة،
لوحة المفاتيح). المعرض الكامل: [screenshots.md](screenshots.md).

## التنزيل والتركيب

| المصدر | الملف |
|---|---|
| [أحدث إصدار](https://github.com/write2mustaf-cpu/bannaa-studio-v2/releases/latest) | الـ APK الحالي مرفقًا بصفحة الإصدار |
| المستودع | [`dist/bannaa-studio-1.17.0.apk`](../dist/bannaa-studio-1.17.0.apk) |
| السابق | [`dist/bannaa-studio-1.16.0.apk`](../dist/bannaa-studio-1.16.0.apk) |

```bash
sha256sum bannaa-studio-1.17.0.apk
# f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814
```

1. نزّل الملف على الهاتف.
2. اسمح بالتركيب من المصدر عند الطلب (الإعدادات → التطبيقات → وصول خاص → تركيب تطبيقات غير معروفة).
3. افتح الملف وثبّت.
4. التحديث فوق نسخة مثبّتة يعمل إن كان مفتاح التوقيع نفسه. **لا يوجد مفتاح توقيع في هذا المستودع.**

الأذونات المطلوبة ثلاثة فقط: `INTERNET` (لنقطة نهاية المساعد)، `REQUEST_INSTALL_PACKAGES` (لتركيب
ما تبنيه)، `POST_NOTIFICATIONS` (تقدّم البناء).

التفصيل: [installation.md](installation.md).

## البناء من المصدر

تحتاج **JDK 17** و**Android SDK** فيه `platforms;android-36` و`build-tools;36.0.0`. Gradle يأتي
مع المستودع.

```bash
cd android
./gradlew :app:testDebugUnitTest     # الاختبارات
./gradlew :app:assembleDebug         # APK للتجربة
./gradlew :app:assembleRelease       # R8 + تصغير الموارد
```

التوقيع: `android/keystore.properties` (متجاهَل من Git) أو `M3E_KEYSTORE`، `M3E_STORE_PASSWORD`،
`M3E_KEY_PASSWORD`. بلا مفتاح يُستخدم مفتاح التصحيح للتجربة فقط.

التفصيل: [building.md](building.md)، وللبناء داخل الجهاز: [../android/BUILD.md](../android/BUILD.md).

## المعمارية

```
app        الواجهة، النموذج، المساعد، وباني الـ APK
runtime    الشيفرة التي تُشحن داخل كل APK يبنيه التطبيق
macrobenchmark  قياس الإقلاع والملف الأساسي
```

قواعد لا تُخترق: لا WebView ولا ملفات ويب في أي مكان؛ الباني في عملية منفصلة؛ ولا يُعلن بناء
ناجحًا قبل قراءة الملف الناتج والتحقق من توقيعه.

التفصيل: [architecture.md](architecture.md) وخريطة الملفات في [source-map.md](source-map.md).

## الجودة والاختبارات

| ما | النتيجة |
|---|---|
| اختبارات الوحدة وRobolectric | **324 اختبارًا، 0 فشل، 0 خطأ**، و27 متخطّى بسبب مذكور — في 61 ملف اختبار |
| فحوص كل طلب سحب | `build` (بناء + اختبارات)، `docs`، `analyze (java-kotlin)` بـ CodeQL، `dependency-review` |
| فحص المستودع | `./scripts/verify.sh` — بصمات ملفات التطبيق، وكل رابط محلي، ولا مفتاح مكتوب |
| الإصدارات الموقّعة | تُبنى في CI من أسرار، وتُرفض إن كان الموقّع مفتاح التصحيح |

لا رقم في هذا الجدول تقديري؛ المصدر هو [verification.md](verification.md).

```bash
./scripts/verify.sh                # الملفات والروابط والأسرار — بلا JDK
./scripts/verify.sh --with-tests   # ويضيف الاختبارات
```

## هيكل المستودع

```
bannaa-studio-v2/
├── android/                 التطبيق — لا يُعدَّل إلا بطلب صريح
├── dist/                    ملفات APK الجاهزة وبصماتها
├── assets/branding/         الشعار واللافتة وصورة المشاركة
├── docs/                    التوثيق كاملًا
├── scripts/                 verify.sh و check-links.py و setup-repo-settings.sh
├── .github/                 الفحوص، Dependabot، CODEOWNERS، القوالب
└── LICENSE · NOTICE         رخصة MIT وإشعارات المصادر
```

## الوثائق

| الملف | ما فيه |
|---|---|
| [README.md](README.md) | فهرس التوثيق |
| [features.md](features.md) | كل ميزة بالتفصيل |
| [installation.md](installation.md) | التركيب والمتطلبات والأذونات وأول تشغيل |
| [building.md](building.md) | البناء والتوقيع والتحقق من المصدر |
| [architecture.md](architecture.md) | الوحدات ومسار البيانات والقواعد |
| [source-map.md](source-map.md) | خريطة الشيفرة: كل مجلد ونقطة بدايته |
| [releases.md](releases.md) | الإصدارات والبصمات وكيف يُصنع إصدار |
| [branches.md](branches.md) | سياسة الفروع والوسوم |
| [faq.md](faq.md) | أسئلة التنزيل والتركيب والبناء |
| [verification.md](verification.md) | سجل التحقق وبصمات الملفات |

## الأسئلة الشائعة

**هل يبني APK على الهاتف فعلًا؟** نعم، في عملية `:builder` منفصلة، ويُقرأ الناتج ويُتحقق من توقيعه
قبل إعلان النجاح.

**هل يحتاج الإنترنت؟** لا. التصميم والمعاينة والبناء تعمل بلا شبكة؛ الشبكة للمساعد فقط.

**أي نسخة أندرويد؟** أندرويد 10 (API 29) فأحدث، و`targetSdk 36`.

**هل الصور حقيقية؟** هي رسم لشجرة Compose التي يشغّلها التطبيق، بدقّات أجهزة حقيقية، من اختبارات اللقطات — لا رسومات يدوية. أما لقطة الجهاز، وهي الوحيدة التي تُظهر اللمس والحركة، فلم تُؤخذ بعد. انظر [المعرض](screenshots.md).

المزيد: [faq.md](faq.md).

## المساهمة والأمان

اقرأ [CONTRIBUTING.md](../CONTRIBUTING.md) و[قواعد السلوك](../CODE_OF_CONDUCT.md). أهم بند:
**قل ما لم تختبره.** البند غير المُختبَر يُذكر ولا يُخفى.

`main` محمي: لا force push ولا حذف، وطلب سحب إلزامي، ولا دمج قبل نجاح `build` و`docs` و
`analyze (java-kotlin)`.

الثغرات تُبلَّغ سرًّا لا في المشكلات العامة: [SECURITY.md](../SECURITY.md).

## الرخصة

MIT — انظر [LICENSE](../LICENSE) و[NOTICE](../NOTICE).

## روابطنا والدعم — Official Links & Support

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

---

<p align="center">
  <a href="../README.md">English front page</a> ·
  <a href="README.md">Documentation index</a>
</p>

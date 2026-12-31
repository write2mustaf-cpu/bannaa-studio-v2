# Security Policy · سياسة الأمان

<div dir="rtl">

## الإصدارات المدعومة

| الإصدار | مدعوم |
|---|---|
| 1.17.x | ✅ |
| 1.16.x وأقدم | ❌ — حدّث أولًا، فالثغرة قد تكون أُصلحت |

## الإبلاغ عن ثغرة

**لا تفتح مشكلة عامة لثغرة.** البلاغ العام يكشف المستخدمين قبل أن يُصلَح شيء.

أرسل البلاغ إلى أحد القنوات الخاصة التالية:

| القناة | العنوان |
|---|---|
| البريد الإلكتروني | [mwings740@gmail.com](mailto:mwings740@gmail.com) — اكتب في العنوان `SECURITY` |
| تيليجرام (خاص) | [قناة التحديثات الرسمية](https://t.me/SourceForging) — اطلب محادثة خاصة |

أو استخدم تبويب **Security → Report a vulnerability** في هذا المستودع، وهو قناة خاصة لا يراها
أحد غير المشرف.

### ما نطلبه في البلاغ

1. الإصدار (من شاشة «حول» في التطبيق) ونوع الجهاز وإصدار أندرويد.
2. خطوات إعادة الإنتاج، بأقل عدد ممكن.
3. الأثر المتوقع: ما الذي يُكشف أو يُنفَّذ؟
4. إثبات مفهوم إن أمكن (سجل، ملف مشروع، لقطة).

### ما نتعهد به

* إقرار بالاستلام خلال **7 أيام**، وتقييم أولي خلال **14 يومًا**.
* إصلاح أو خطة زمنية معلنة، وتحديثك عند كل تغيير في الحالة.
* ذكرك في ملاحظات الإصدار إن رغبت.
* لا ملاحقة قانونية لباحث يعمل بحسن نية ويلتزم بعدم الكشف قبل الإصلاح. **الكشف المنسّق: 90 يومًا**
  أو حتى صدور الإصلاح، أيهما أسبق.

## نطاق المراجعة

**داخل النطاق**

* تطبيق `ai.m3ecanvas.app`: اللوحة، المصمم، المعاينة، الإعدادات.
* باني الـ APK داخل التطبيق: `build/apk/` (Axml، Arsc، Png)، التوقيع `apksig` v2/v3، `ApkCheck`.
* تخزين مفتاح المساعد (AES-GCM في Android Keystore) و`data/AiClient.kt`.
* عميل MCP وOAuth في `data/`، ومسارات الاستيراد/التصدير (`.bnaa`).
* `android:exported` و`FileProvider` و`Intent` filters في `AndroidManifest.xml`.
* سير عمل GitHub Actions في هذا المستودع (صلاحيات، حقن، تسريب أسرار).

**خارج النطاق**

* أعطال تحتاج جهازًا مُروّتًا أو وصولًا فيزيائيًا.
* نقاط نهاية الذكاء الاصطناعي الخارجية التي يضبطها المستخدم بنفسه (مزوّد ثالث).
* هجمات الحرمان من الخدمة، وهندسة الاجتماعية، وأخطاء الإملاء.
* الإصدارات القديمة التي خرجت من الدعم.

## كيف يحفظ هذا المستودع الأسرار

| القاعدة | كيف تُنفَّذ |
|---|---|
| لا مفاتيح توقيع في المستودع | `keystore.properties` و`*.jks` و`*.keystore` في `.gitignore`؛ البناء يقرأها من الملف أو من متغيرات `M3E_*` |
| لا مفاتيح ذكاء اصطناعي في الشيفرة | مفتاح المستخدم يُدخل في التطبيق ويُخزَّن مشفّرًا على الجهاز فقط |
| لا أسرار في سجلات البناء | السجلات تُظهر أسماء الخطوات لا القيم |
| أقل صلاحية لـ Actions | `permissions: contents: read` افتراضيًا في كل سير عمل، ويرتفع للقراءة فقط عند الحاجة |
| كشف الأسرار | Secret Scanning وPush Protection مفعّلان، ويحجبان الدفع قبل أن يصل |
| الاعتماديات | Dependabot أسبوعيًا + Dependency review على كل طلب سحب |
| الثغرات الخاصة | Private vulnerability reporting مفعّل |

## الإفصاح

لا يوجد برنامج مكافآت مالي. الشكر في ملاحظات الإصدار هو المتاح، وهو صادق.

</div>

---

## English

### Supported versions

| Version | Supported |
|---|---|
| 1.17.x | ✅ |
| 1.16.x and older | ❌ — update first; the issue may already be fixed |

### Reporting a vulnerability

Do **not** open a public issue for a vulnerability. Use one of:

* **Email:** [mwings740@gmail.com](mailto:mwings740@gmail.com) with `SECURITY` in the subject.
* **GitHub:** the **Security → Report a vulnerability** tab of this repository (private advisory).
* **Telegram:** request a private chat through the [official updates channel](https://t.me/SourceForging).

Please include the app version (Settings → About), device and Android version, minimal reproduction
steps, expected impact, and a proof of concept if you have one.

We acknowledge within **7 days**, give a first assessment within **14 days**, and coordinate
disclosure for **90 days** or until a fix ships, whichever comes first. Good-faith researchers are
not pursued; we ask only that you do not disclose before the fix.

### Scope

**In scope:** the `ai.m3ecanvas.app` app (canvas, designer, preview, settings), the on-device APK
builder (`build/apk/`, apksig v2/v3 signing, `ApkCheck`), assistant key storage (AES-GCM in Android
Keystore), the MCP/OAuth client, project import/export (`.bnaa`), exported components and
`FileProvider` in `AndroidManifest.xml`, and this repository's GitHub Actions workflows.

**Out of scope:** issues requiring a rooted device or physical access, third-party AI endpoints the
user configures themselves, denial of service, social engineering, and unsupported versions.

### Secret handling in this repository

* No signing keys are committed. `keystore.properties`, `*.jks` and `*.keystore` are ignored; builds
  read the key from that file or from `M3E_KEYSTORE`, `M3E_STORE_PASSWORD`, `M3E_KEY_PASSWORD`.
* User API keys are entered in the app and stored AES-GCM encrypted in the Android keystore. They
  never appear in source, logs, or exports.
* Workflows default to `permissions: contents: read` and raise it only where a step needs more.
* Secret scanning and push protection are enabled; dependency updates and dependency review run on
  every pull request.

### Disclosure

There is no paid bounty. Credit in the release notes is what we can offer, and it is honest.

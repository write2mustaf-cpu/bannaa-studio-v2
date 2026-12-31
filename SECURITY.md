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

## تنبيهات Dependabot: ماذا تعني هنا

المستودع يفتح تنبيهات Dependabot تلقائيًا. عند إنشاء النسخة كانت **٣٠ تنبيهًا مفتوحًا**، وكلها
مُبلَّغ عنها على `android/settings.gradle.kts`، أي على **مسار أدوات البناء** لا على شيفرة التطبيق:

| الحزمة | الشدّة | موجودة في الـ APK المنشور؟ |
|---|---|---|
| `io.netty:*` | حرجة/عالية/متوسطة | **لا** |
| `org.bouncycastle:*` | حرجة/عالية/متوسطة | **لا** |
| `com.google.guava:*` | عالية | **لا** |
| `com.squareup.wire:*` | عالية | **لا** |
| `io.opentelemetry:*` | متوسطة | **لا** |
| `org.json:json` | متوسطة | **لا** (المستخدم هو `org.json` المدمج في أندرويد) |
| `org.jetbrains.kotlin:kotlin-gradle-plugin` | متوسطة | **لا** |

الأدلّة، ويُعاد إنتاجها بأمر واحد:

```bash
# ١) ما يدخل فعلاً في زمن التشغيل
cd android && ./gradlew -q :app:dependencies --configuration debugRuntimeClasspath | grep -iE "netty|bouncycastle|guava|wire|opentelemetry"

# ٢) ما وصل فعلاً إلى الـ APK المنشور
python3 - <<'EOF'
import zipfile
blob = b''.join(zipfile.ZipFile('dist/bannaa-studio-1.17.0.apk').read(n)
                for n in zipfile.ZipFile('dist/bannaa-studio-1.17.0.apk').namelist() if n.endswith('.dex'))
for name, needle in {'netty': b'Lio/netty', 'bouncycastle': b'Lorg/bouncycastle',
                     'guava': b'Lcom/google/common', 'wire': b'Lcom/squareup/wire',
                     'opentelemetry': b'Lio/opentelemetry'}.items():
    print(name, 'PRESENT' if needle in blob else 'absent')
EOF
```

الخلاصة: هذه الثغرات في **أدوات البناء** التي تعمل على حاسوب المطوّر أو في CI، لا في التطبيق الذي
يُثبّته المستخدم. لا يعني ذلك أنها بلا خطر — أداة بناء مصابة تُشغّل شيفرة على جهازك — لكنها ليست
ثغرة في التطبيق المنشور، ولا تُعالَج بتغيير ملفات التطبيق. تُعالَج بتحديث Gradle وAGP وJDK، وهذا
ما تفعله طلبات Dependabot المفتوحة.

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

### Dependabot alerts: what they mean here

The repository turns on Dependabot alerts by default. When this copy was made it carried **30 open
alerts**, every one of them reported against `android/settings.gradle.kts` — the **build toolchain**
graph, not app code:

| Package | Severity | Present in the shipped APK? |
|---|---|---|
| `io.netty:*` | critical/high/medium | **no** |
| `org.bouncycastle:*` | critical/high/medium | **no** |
| `com.google.guava:*` | high | **no** |
| `com.squareup.wire:*` | high | **no** |
| `io.opentelemetry:*` | medium | **no** |
| `org.json:json` | medium | **no** (Android's own `org.json` is the one used) |
| `org.jetbrains.kotlin:kotlin-gradle-plugin` | medium | **no** |

The evidence, reproducible with one command:

```bash
cd android && ./gradlew -q :app:dependencies --configuration debugRuntimeClasspath \
  | grep -iE "netty|bouncycastle|guava|wire|opentelemetry"
```

and the symbol scan over `classes.dex` shown in the Arabic section above.

So: these are vulnerabilities in the **build tooling** that runs on a developer machine or in CI, not
in the app a user installs. That is not the same as harmless — an infected build tool runs code on
your machine — but it is not a shipped vulnerability, and it is not fixed by changing app files. It
is fixed by moving Gradle, AGP and the JDK forward, which is what the open Dependabot pull requests
are for.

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

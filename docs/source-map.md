# خريطة الشيفرة · Source map

<div dir="rtl">

هذه الخريطة مأخوذة كما هي من توثيق المشروع الأصلي، مع تصحيح المسارات والروابط. الغرض منها أن
تعرف من أين تبدأ القراءة قبل أن تفتح أي ملف.

## الشجرة

كل شيء هنا مكتوب بـ Kotlin وCompose. المُصيِّر الذي تراه على اللوحة هو نفسه الذي يرسم مصغّرات
المشاريع، وهو نفسه الذي يُترجم إلى dex داخل الـ APK الذي يبنيه التطبيق لنفسه.

```
bannaa-studio-v2/
├── android/
│   ├── app/                      التطبيق: الواجهة، النموذج، وباني الـ APK
│   │   ├── src/main/kotlin/ai/m3ecanvas/
│   │   │   ├── MainActivity.kt    نقطة الدخول الوحيدة
│   │   │   ├── core/              النموذج والثيم والترجمة والموجّه — بلا Compose
│   │   │   ├── data/              التخزين، ملفات المشاريع، المساعد، MCP
│   │   │   ├── ui/                كل بكسل: App، AppModel، ثم المجلدات التالية
│   │   │   │   ├── canvas/        اللوحة (سحب، تحديد، خطوط إرشاد) والمُصيِّر
│   │   │   │   ├── screens/       المشاريع، المصمم، المعاينة، الإعدادات، اللوحات
│   │   │   │   ├── components/    الأزرار الكبسولية، الحقول، البطاقات، الحوارات
│   │   │   │   ├── editor/        محرّر الأكواد ومُلوِّن النصّ
│   │   │   │   └── theme/         تحويل رموز الثيم إلى ألوان وأنماط
│   │   │   ├── build/             بناء APK داخل الجهاز (aapt2، dex، توقيع)
│   │   │   │   └── apk/           Axml، Arsc، Png، Manifest — بصيغة ثنائية بخط اليد
│   │   │   └── install/           تنصيب الناتج على الجهاز
│   │   ├── src/main/res/          الموارد: الأيقونة، القيم، values-ar
│   │   └── src/test/              الاختبارات: 266 اختبارًا
│   ├── runtime/                   المُصيِّر الذي يحمله الـ APK المولَّد داخل التطبيق
│   ├── macrobenchmark/            قياس الإقلاع والملف الأساسي
│   └── BUILD.md                   كيف يُبنى APK على الجهاز، خطوة بخطوة
├── .github/                       قوالب المشكلات وطلب السحب
├── PARITY.md                      بند بند: ما أُثبت أنه يعمل، وما لم يُختبر
├── android/STATUS.md                      سجل الجولات: ما فُعل وما تأجّل
├── CONTRIBUTING.md                كيف تساهم
└── LICENSE · NOTICE
```

| المجلد | ما فيه | ابدأ القراءة من |
|---|---|---|
| [`core/`](../android/app/src/main/kotlin/ai/m3ecanvas/core) | النموذج (`Doc`، `Frame`، `Group`، `Item`)، رموز الثيم، الموجّه، الترجمة بسبع لغات، الترتيب التلقائي. لا يعرف شيئًا عن Compose. | [`Model.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/core/Model.kt) · [`I18n.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/core/I18n.kt) · [`Prompt.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/core/Prompt.kt) |
| [`data/`](../android/app/src/main/kotlin/ai/m3ecanvas/data) | الحفظ المحلي، حزمة المشروع (استيراد/تصدير)، عميل المساعد، بروتوكول MCP، OAuth. | [`Store.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/data/Store.kt) · [`AiClient.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/data/AiClient.kt) |
| [`ui/`](../android/app/src/main/kotlin/ai/m3ecanvas/ui) | [`App.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/App.kt) التنقّل، و[`AppModel.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/AppModel.kt) كل حالة التطبيق وأوامرها. | [`AppModel.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/AppModel.kt) |
| [`ui/canvas/`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/canvas) | اللوحة والإيماءات وحدود التحديد، و[`Renderer.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/canvas/Renderer.kt) الذي يرسم المكوّنات الثلاثين. | [`Renderer.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/canvas/Renderer.kt) |
| [`ui/screens/`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/screens) | الشاشات الخمس ولوحات المصمم (المكوّنات، الطبقات، الثيم، الخصائص، الموجّه). | [`DesignerScreen.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/screens/DesignerScreen.kt) · [`Inspector.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/screens/Inspector.kt) |
| [`ui/components/`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/components) | الأزرار والحقول والحوارات المشتركة — كل ما يلمسه الإصبع. | [`Common.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/components/Common.kt) · [`Controls.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/components/Controls.kt) |
| [`ui/editor/`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/editor) | محرّر الأكواد: الأسطر، الأرقام، التلوين. | [`CodeText.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/editor/CodeText.kt) |
| [`ui/theme/`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/theme) | من الرمز (`primary`) إلى اللون، والزوايا، والحركة. | [`Theme.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/theme/Theme.kt) |
| [`build/`](../android/app/src/main/kotlin/ai/m3ecanvas/build) | بناء APK داخل الجهاز: dex عبر D8، ثم [`apk/`](../android/app/src/main/kotlin/ai/m3ecanvas/build/apk) لتوليد Axml وArsc وPng والتوقيع. | [`BuildEngine.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/build/BuildEngine.kt) · [`apk/ApkAssembler.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/build/apk/ApkAssembler.kt) |
| [`install/`](../android/app/src/main/kotlin/ai/m3ecanvas/install) | تسليم الـ APK إلى مدير الحزم. | [`ApkInstaller.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/install/ApkInstaller.kt) |
| [`res/`](../android/app/src/main/res) | الأيقونة والقيم، ومجلد `values-ar` للنصوص التي يقرأها أندرويد نفسه. | — |
| [`src/test/`](../android/app/src/test/kotlin/ai/m3ecanvas) | 266 اختبارًا: واجهة تُضغط فعلًا، ومصيّر يُقارن بالصور، وبناء APK يُقرأ مرة أخرى. | [`PantryTest.kt`](../android/app/src/test/kotlin/ai/m3ecanvas/PantryTest.kt) · [`SnapTest.kt`](../android/app/src/test/kotlin/ai/m3ecanvas/SnapTest.kt) |
| [`runtime/`](../android/runtime) | نسخة المُصيِّر التي تُشحن داخل الـ APK المولَّد، فتعمل بلا التطبيق. | [`DesignView.kt`](../android/runtime/src/main/kotlin/ai/m3ecanvas/runtime/DesignView.kt) |
| [`macrobenchmark/`](../android/macrobenchmark) | قياس زمن الإقلاع والملف الأساسي. | — |
</div>

---

## English

Every folder and what it holds, with the file to start from. The same map, shorter, is in
[`architecture.md`](architecture.md); the app-level version is in
[`android/README.md`](../android/README.md).

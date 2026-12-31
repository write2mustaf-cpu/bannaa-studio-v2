# المعمارية · Architecture

<div dir="rtl">

## الفكرة في سطر

تطبيق أندرويد أصلي ١٠٠٪ يرسم شاشات Material 3 Expressive على الهاتف، ثم يبني لنفسه APK موقّعًا
على الهاتف نفسه — بلا WebView، وبلا ملفات ويب، وبلا شبكة أثناء التصميم.

## الوحدات

| الوحدة | الدور | لا يعتمد على |
|---|---|---|
| `:app` | كل ما يراه المستخدم: المشاريع، المصمم، المعاينة، الإعدادات، وبناء الـ APK | — |
| `:runtime` | الشيفرة التي تُشحن **داخل** كل APK يبنيه التطبيق، فتعمل بلا التطبيق | Compose، AndroidX |
| `:macrobenchmark` | قياس زمن الإقلاع والملف الأساسي | — |

`:runtime` يقرأ **نفس** `core/` من `:app` عبر `sourceSets["main"].kotlin.srcDir(...)`، فالنموذج
واحد ولا يوجد نموذجان يتباعدان.

## مسار البيانات

```
مستخدم
  │  إيماءة على اللوحة
  ▼
ui/canvas/CanvasStage ──► ui/AppModel (كل الحالة والأوامر)
                              │
                              ▼
                       core/Model.kt  (Doc · Frame · Group · Item)
                              │
              ┌───────────────┼────────────────┐
              ▼               ▼                ▼
     data/Store.kt     ui/canvas/Renderer   build/DesignSourceGen
     (JSON مشفّر)      (نفس المصيّر في       (مشروع Android كامل)
                        المصغّرات والمعاينة)
                              │
                              ▼
                       build/apk/ApkAssembler
                       Axml · Arsc · Png · dex · توقيع apksig
                              │
                              ▼
                       ApkCheck: يُقرأ الـ APK مرة أخرى قبل إعلان النجاح
```

المُصيِّر واحد: هو الذي يرسم المصغّرات، واللوحة، والمعاينة، والشاشة الناتجة. لذلك لا يوجد
«شكل في المحرّر» و«شكل في الناتج» يفترقان.

## قواعد لا تُخترق

1. **أصلي ١٠٠٪.** لا WebView، ولا `assets/*.html`، ولا شاشة تُرسم بـ HTML.
2. **لا شبكة في التصميم.** الشبكة تُستخدم فقط في المساعد حين يضغط المستخدم إرسال، وبمفتاحه.
3. **كل نص يمرّ من `core/I18n.kt`.** لا نصّ مكتوب داخل `Composable`.
4. **كل حقل جديد في النموذج `null` افتراضيًا**، فمشروع قديم يُفتح كما كان.
5. **البناء يُثبت نفسه:** `ApkCheck` يقرأ الملف الناتج ويتحقق من التوقيع قبل أن يقول «تم».

## من أين تبدأ القراءة

| تريد أن تفهم | اقرأ |
|---|---|
| النموذج والثيم والترجمة | [`core/Model.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/core/Model.kt) |
| كل حالة التطبيق وأوامرها | [`ui/AppModel.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/AppModel.kt) |
| الرسم | [`ui/canvas/Renderer.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/canvas/Renderer.kt) |
| بناء APK داخل الجهاز | [`build/BuildEngine.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/build/BuildEngine.kt) و[`BUILD.md`](../android/BUILD.md) |
| خريطة الملفات الكاملة | [`android/README.md`](../android/README.md) |

## الأدوات

| ماذا | الإصدار |
|---|---|
| Kotlin | 2.2.21 |
| Android Gradle Plugin | 8.13.2 |
| Gradle | 8.14.3 |
| JDK | 17 |
| compileSdk / targetSdk | 36 |
| minSdk | 29 |
| Compose BOM | 2025.09.00 |
| Material 3 | 1.4.0 |
| apksig | 8.7.3 |
| BouncyCastle | 1.78.1 |

</div>

---

## English

### One line

A 100% native Android app that designs Material 3 Expressive screens on the phone and then builds a
signed APK for itself, on the phone — no WebView, no web files, no network while designing.

### Modules

| Module | Role | Does not depend on |
|---|---|---|
| `:app` | Everything the user sees: projects, designer, preview, settings, and the APK builder | — |
| `:runtime` | The code shipped **inside** every APK the studio builds, so it runs without the studio | Compose, AndroidX |
| `:macrobenchmark` | Startup and baseline-profile measurement | — |

`:runtime` compiles the **same** `core/` sources as `:app` (`sourceSets["main"].kotlin.srcDir(...)`),
so there is one document model, never two that drift.

### Data flow

```
gesture → ui/canvas/CanvasStage → ui/AppModel → core/Model (Doc · Frame · Group · Item)
                                          │
                  ┌───────────────────────┼────────────────────────┐
                  ▼                       ▼                        ▼
          data/Store (encrypted)   ui/canvas/Renderer      build/DesignSourceGen
                                   (thumbnails, canvas,    (a complete Android project)
                                    preview — one renderer)
                                          │
                                          ▼
                              build/apk/ApkAssembler
                              Axml · Arsc · Png · dex · apksig v2/v3
                                          │
                                          ▼
                              ApkCheck reads the APK back before "done"
```

### Non-negotiable rules

1. **Native, 100%.** No WebView, no `assets/*.html`, no HTML-drawn screen.
2. **No network while designing.** The network is used only when the user sends an assistant request,
   with their own key.
3. **Every string goes through `core/I18n.kt`.**
4. **New model fields default to `null`** so older saved projects open unchanged.
5. **The build proves itself:** `ApkCheck` re-reads the produced APK and verifies the signature
   before reporting success.

### Where to start reading

| To understand | Read |
|---|---|
| Model, theme, translations | [`core/Model.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/core/Model.kt) |
| All app state and commands | [`ui/AppModel.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/AppModel.kt) |
| Drawing | [`ui/canvas/Renderer.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/ui/canvas/Renderer.kt) |
| On-device APK building | [`build/BuildEngine.kt`](../android/app/src/main/kotlin/ai/m3ecanvas/build/BuildEngine.kt), [`BUILD.md`](../android/BUILD.md) |
| Full file map | [`android/README.md`](../android/README.md) |

### Toolchain

Kotlin 2.2.21 · AGP 8.13.2 · Gradle 8.14.3 · JDK 17 · compileSdk/targetSdk 36 · minSdk 29 ·
Compose BOM 2025.09.00 · Material 3 1.4.0 · apksig 8.7.3 · BouncyCastle 1.78.1.

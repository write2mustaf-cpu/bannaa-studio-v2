# Using Bannaa Studio — الاستخدام

A walkthrough from an empty phone to an installed APK. The labels in `code` are the English
interface strings as they appear in the app.

If a step does not match what you see, the app and this page disagree — that is a documentation bug,
and the [documentation issue template](../.github/ISSUE_TEMPLATE/documentation.yml) exists for it.

## 1. First run

1. Install the APK ([installation.md](installation.md)).
2. The **Welcome** screen explains what the studio does and asks for a language.
3. Pick a language — Arabic, English, Russian, Hindi, Japanese, Korean or Simplified Chinese. Arabic
   switches the whole layout to right-to-left.
4. You land on **Projects**.

You can change the language later in **Settings**.

## 2. Create a project

| Path | What you get |
|---|---|
| `Create project` → a template | Six templates — reading list, budget, trips, workout log, plant care, pantry — each with its own palette and one ready screen |
| `Create project` → `Blank project` | One empty screen, and you build everything |

Each card in **Projects** shows a live thumbnail: the same renderer that draws the canvas draws the
thumbnail, so the card is the design, not a cached picture.

`Search projects` filters by name. `Import project` brings in an exported file; `Export project`
writes one out.

## 3. Add a screen

`Add screen` adds a screen to the project. A project can hold several — that is what the arrows in the
designer are for (see step 6).

`Duplicate screen` copies the current one, `Rename` and `Delete screen` are in the same place, and
`Delete screen` asks first.

## 4. Add parts

Open the **Parts** panel from the rail. A part is a UI element: text, button, image, card, chip,
checkbox, slider, tab bar, bottom bar, search bar, FAB and the rest of the set the app ships.

Pick a part and it lands on the current screen. `Undo` and `Redo` sit in the tool strip; nothing is
final until you save.

## 5. Arrange it

| Action | How |
|---|---|
| Move | drag the part on the canvas |
| Resize | drag a selection grip |
| Align to neighbours | alignment guides appear while you drag; `Align` applies an alignment from the panel |
| Change stacking | the **Layers** panel, where the tree can be reordered by drag |
| Lock something in place | `Lock` in **Layers** |
| Copy | `Duplicate` |

## 6. Connect screens

A dashed arrow between two frames is an action: the user taps a part on the first screen and lands on
the second. Draw one by connecting a part to a target screen; the arrow is what the preview and the
exported app both follow.

## 7. Style it

The **Properties** panel has three tabs:

1. **Position and size** — x, y, width, height, alignment.
2. **Appearance** — margins, padding, border, shadow, corner radius, fill.
3. **Typography** — family, size, weight, colour, alignment.

Twenty-one typefaces are bundled with the app, not downloaded, so a design opens the same way with no
network.

## 8. Set the theme

The **Theme** panel drives the palette from a single source colour. `Dark mode` previews the dark
variant, and the exported project carries its own theme, so the APK matches the design rather than
the phone's defaults.

## 9. Preview

`Preview` runs the screen large, as the exported app will show it:

- a tap follows the arrow you drew;
- a screen taller than the viewport scrolls;
- a timer counts down, pauses and resets — live, not simulated.

`Back to the designer` returns you to the canvas.

## 10. The assistant (optional)

The **Assistant** panel talks to any OpenAI-shaped endpoint. It needs an address and a key, both
yours; the app ships no key and no account.

1. Add the endpoint and the key.
2. `Connect` verifies the connection.
3. Ask for a design, or ask for an edit to what is on the screen.
4. Read the proposal, then `Apply` — nothing changes before you press it.

The key is encrypted with AES-GCM in the Android Keystore. It is not written in plain text and not
logged. The network is used only when you press send.

## 11. Build the APK

`Build APK` opens the builder. This is the part that makes the project unusual: the APK is assembled
and signed on the device — no compiler, no `aapt2`, no server, no internet.

| Setting | What it decides |
|---|---|
| `APK` / `Studio project` / `AAB` | what to produce; an Android Studio project is always written as well |
| `Debug` / `Release` | the variant; `Release` is the one to distribute |
| `Package name` | the app id, for example `ai.m3ecanvas.pantry` |
| `Version name` / `Version code` | what the store and the updater read |
| `Orientation` | `Auto`, `Portrait`, `Landscape` |
| `Icon` | `Gear`, `Layers`, `Circle` |
| Signing key | `Debug`, or `Create key` to make a keystore on the device |
| `Package protection` | binds the resources to the signature, so an edited APK stops being valid |

Then press build. Every step is logged as it happens, and `Cancel build` stops it. When it finishes,
`ApkCheck` re-reads the produced file and verifies the signature before the app says `APK built` — a
success message here means the file was read back, not that a step returned.

`Install` hands the APK to Android's installer, or share the file instead.

**Keep the key.** An APK signed with a different key cannot update over the previous one. `Create key`
stores it on the device; export it before you change phones.

## 12. Export the project

`Export project` writes the project as a file — a zip, or the Android Studio project the builder
generated. Nothing leaves the device unless you send it.

## When something goes wrong

| Symptom | Cause, most often |
|---|---|
| `Install` refuses the file | the installed app was signed with another key — uninstall it first, and keep one key from then on |
| Build fails at the start | a package name that Android rejects; it needs at least two segments, like `com.example.app` |
| The preview does not follow a tap | the arrow was never drawn between those two screens |
| The assistant says `Connection failed` | the endpoint address or the key; `Connect` tests the pair before anything is sent |
| A screen looks empty after import | the project came from a newer version than the app you run |

More: [faq.md](faq.md).

---

## بالعربية — الاستخدام خطوة بخطوة

1. **أول تشغيل**: شاشة الترحيب تشرح التطبيق وتطلب اللغة؛ العربية تقلب التخطيط كاملًا إلى RTL.
2. **مشروع جديد**: `Create project` مع قالب جاهز (ستة قوالب) أو `Blank project` لصفحة فارغة.
   كل بطاقة في المشاريع تُرسم بالمُصيِّر نفسه، فالمصغّرة هي التصميم لا صورة مخزّنة.
3. **شاشة**: `Add screen` تضيف شاشة، و`Duplicate screen` تنسخها.
4. **العناصر**: لوحة **Parts** فيها العناصر (نص، زر، صورة، بطاقة، شرائح، شريط سفلي، FAB…).
5. **الترتيب**: السحب على اللوحة، مقابض التحديد للحجم، خطوط المحاذاة أثناء السحب، و`Align`.
   إعادة الترتيب من **Layers**، والقفل `Lock`، والنسخ `Duplicate`.
6. **الانتقالات**: السهم المتقطّع بين إطارين هو إجراء: يضغط المستخدم عنصرًا فينتقل إلى الشاشة
   الثانية. المعاينة والتطبيق المصدَّر يتبعان السهم نفسه.
7. **التنسيق**: **Properties** بثلاثة تبويبات: الموضع والحجم، المظهر، الخطوط. و21 خطًّا مرفقة
   بالتطبيق لا تُنزَّل من الشبكة.
8. **الثيم**: لوحة **Theme** تشتقّ اللوحة اللونية من لون واحد، و`Dark mode` يعاين الداكن،
   والمشروع المصدَّر يحمل ثيمه معه.
9. **المعاينة**: `Preview` تشغّل الشاشة كبيرة؛ اللمس يتبع السهم، والطويل يتمرّر، والمؤقّت يعمل فعلًا.
10. **المساعد** (اختياري): أي نقطة نهاية بشكل OpenAI بمفتاحك، مشفّر في Android Keystore، ولا
    يُطبَّق شيء قبل `Apply`.
11. **البناء**: `Build APK` — الـ APK يُجمَّع ويُوقَّع على الجهاز بلا مُصرِّف ولا `aapt2` ولا
    إنترنت. اختر `Debug` أو `Release`، واضبط اسم الحزمة ورقم الإصدار والأيقونة والمفتاح
    (`Create key`). وعند الانتهاء يقرأ `ApkCheck` الملف ويتحقق من توقيعه قبل إعلان `APK built`.
    **احتفظ بالمفتاح**: نسخة موقّعة بمفتاح آخر لا تُحدِّث فوق السابقة.
12. **التصدير**: `Export project` يكتب المشروع ملفًّا؛ لا شيء يخرج من الجهاز إلا إن أرسلته.

وجاء في آخر الصفحة جدول أعطال شائعة: رفض التركيب بسبب مفتاح مختلف، اسم حزمة غير صالح، معاينة لا
تتبع اللمس لأن السهم لم يُرسم، وفشل اتصال المساعد بسبب العنوان أو المفتاح.

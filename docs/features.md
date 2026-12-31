# Features — المميزات

Everything on this page exists in the code in `android/`. Where a feature was exercised only by unit
tests rather than on a device, [verification.md](verification.md) says so.

## Projects

| Feature | Behaviour |
|---|---|
| Live thumbnails | Each project card is drawn by the same renderer as the canvas, so the thumbnail is the design, not a cached picture. |
| Six templates | Reading list, budget, trips, workout log, plant care, pantry — each with its own palette. |
| Empty start | A project can begin from an empty canvas instead of a template. |
| Search | Filter projects by name. |
| Import and export | A project moves in and out as a file; nothing leaves the device unless you send it. |
| Deep links | A project can be opened from a link. |

## Designer

| Area | Behaviour |
|---|---|
| Panel rail | Parts, add, layers, theme, assistant, properties. |
| Canvas | Phone frames at 412×892, plus desktop frames for wider layouts. |
| Direct manipulation | Drag, selection grips, alignment guides, dashed arrows for actions between screens. |
| Responsive layout | Below 840dp the rail and the panel take turns; from 840dp the rail, canvas and panel stand as three columns. |
| Tool strip | The editing actions that apply to the current selection. |

## Layers and inspector

| Feature | Behaviour |
|---|---|
| Layers tree | Search, reorder by drag, lock, rename, duplicate. |
| Properties, tab 1 | Position and size. |
| Properties, tab 2 | Appearance: margins, padding, border, shadow, corner radius. |
| Properties, tab 3 | Typography: family, size, weight, colour, alignment. |

## Preview

| Feature | Behaviour |
|---|---|
| Full-screen run | One screen shown large, as it will appear when the exported app runs. |
| Navigation | A tap moves to the next screen using the transition drawn for it. |
| Scrolling | Screens taller than the viewport scroll. |
| Timers | Count down, pause and reset — live, not simulated. |

## Theme and type

| Feature | Behaviour |
|---|---|
| Single source colour | One colour drives the interface palette. |
| Exported theme | The built project carries its own theme, so the APK matches the design. |
| 21 bundled typefaces | Bundled rather than downloaded: a design opens the same way with no network. |

## Assistant

| Feature | Behaviour |
|---|---|
| Endpoint | Any OpenAI-shaped endpoint. You supply the address and the key. |
| Scope | It drafts a whole design, or edits what is on the screen. |
| Apply gate | Nothing changes until you press apply; the proposal is shown first. |
| Key storage | Encrypted with AES-GCM in the Android Keystore. It is not written in plain text and not logged. |
| Network use | Only when you press send. The studio itself needs no connection. |

## Builder

| Feature | Behaviour |
|---|---|
| Separate process | The build runs in a `:builder` process, so a heavy build does not stall the editor. |
| What it writes | Binary XML, resource table, icon, the `runtime` module's `dex`, then `apksig` v2/v3 signing. |
| Live log | Every step is logged as it happens. |
| Cancellation | A running build can be cancelled. |
| Verification | `ApkCheck` re-reads the produced APK and verifies the signature before success is reported. |
| Delivery | Install directly, or share the file. |

## Languages

Arabic, English, Russian, Hindi, Japanese, Korean and Simplified Chinese, with a full right-to-left
layout for Arabic. Language strings live in the app's own translation layer, not only in Android
resource files, so the interface switches without a restart.

## Privacy

| Property | Detail |
|---|---|
| No account | There is no sign-up and no login. |
| No analytics | No telemetry, no crash reporting service, no advertising identifier. |
| No background service | Nothing runs while the app is closed. |
| Permissions | `INTERNET` (your assistant endpoint), `REQUEST_INSTALL_PACKAGES` (to install what you build), `POST_NOTIFICATIONS` (build progress). |

## What this page does not claim

It does not claim a feature that is not in the code, and it does not claim a feature was tested on a
device when it was only exercised in unit tests. For the item-by-item record of what has been proven
and what has not, read [verification.md](verification.md) and [../PARITY.md](../PARITY.md).

---

## بالعربية — ملخّص

* **المشاريع**: مصغّرات حيّة، ستة قوالب، بحث، استيراد وتصدير، روابط.
* **المصمم**: لوحات، إطارات هاتف ومكتب، سحب ومحاذاة، وثلاثة أعمدة من 840dp.
* **الطبقات والمفتّش**: شجرة قابلة للسحب، وثلاثة تبويبات للخصائص.
* **المعاينة**: شاشة كبيرة، انتقالات، تمرير، ومؤقتات حيّة.
* **الثيم والخطوط**: لون واحد يقود الواجهة، و21 خطًّا مضمّنًا بلا تنزيل.
* **المساعد**: نقطة نهاية بشكل OpenAI بمفتاحك، مشفّر في Android Keystore، ولا يُطبَّق شيء قبل ضغطك.
* **البناء**: عملية `:builder` منفصلة، سجل خطوة بخطوة، إلغاء، ثم تحقّق من التوقيع قبل إعلان النجاح.
* **الخصوصية**: لا حساب، ولا تحليلات، ولا خدمة في الخلفية.

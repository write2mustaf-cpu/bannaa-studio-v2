# Screenshots — لقطات الشاشة

Twenty-six images of the real interface. Every pixel comes from the composables the APK runs, drawn
by the app's own screenshot tests at real device resolutions — not hand-drawn mockups, and not
photographs of a phone screen. What a render cannot show is hardware behaviour: touch feedback,
animation timing, a real keyboard.

How they are produced, and how to regenerate them: [assets/screenshots/README.md](../assets/screenshots/README.md).

## Phone — 1236 × 2196 (412 × 732dp at xxhdpi)

| Projects | Designer | Parts | Inspector |
|---|---|---|---|
| <img src="../assets/screenshots/1-projects.png" width="200"> | <img src="../assets/screenshots/2-designer.png" width="200"> | <img src="../assets/screenshots/3-parts.png" width="200"> | <img src="../assets/screenshots/4-inspector.png" width="200"> |
| live thumbnails, search, create | three frames, guides, action arrows | the component shelf | position, size, appearance |

| Preview | Preview, timer | Build | Welcome |
|---|---|---|---|
| <img src="../assets/screenshots/5-preview-home.png" width="200"> | <img src="../assets/screenshots/6-preview-cooking.png" width="200"> | <img src="../assets/screenshots/7-build.png" width="200"> | <img src="../assets/screenshots/9-welcome.png" width="200"> |
| a screen at full size | a running timer | the in-app APK builder | first run |

| Settings | Settings, dark | Assistant | Code |
|---|---|---|---|
| <img src="../assets/screenshots/8-settings.png" width="200"> | <img src="../assets/screenshots/8b-settings-night.png" width="200"> | <img src="../assets/screenshots/10-assistant.png" width="200"> | <img src="../assets/screenshots/11-code.png" width="200"> |
| preferences | the same screen at night | endpoint, model, prompt | what the studio writes |

## Panels

| Parts | Layers | Theme | Inspector | Assistant |
|---|---|---|---|---|
| <img src="../assets/screenshots/p1-parts.png" width="160"> | <img src="../assets/screenshots/p2-layers.png" width="160"> | <img src="../assets/screenshots/p3-theme.png" width="160"> | <img src="../assets/screenshots/p4-inspector.png" width="160"> | <img src="../assets/screenshots/p5-assistant.png" width="160"> |

## Dark theme — 824 × 1784

| Projects | Designer |
|---|---|
| <img src="../assets/screenshots/d2-projects.png" width="240"> | <img src="../assets/screenshots/d1-designer.png" width="240"> |

## Narrow phone — 640 × 1280 (320dp)

| Projects | Build | Settings |
|---|---|---|
| <img src="../assets/screenshots/n1-projects-320.png" width="200"> | <img src="../assets/screenshots/n2-build-320.png" width="200"> | <img src="../assets/screenshots/n3-settings-320.png" width="200"> |

The 320dp profile is the smallest width the layout claims to support; these images are what that
claim looks like.

## Tablet — 1260 × 2241 (840dp, scaled to 50% of the 2520 × 4482 render)

| Designer, three columns | Theme | Inspector, trigger | Inspector, alignment |
|---|---|---|---|
| <img src="../assets/screenshots/t1-designer-wide.png" width="220"> | <img src="../assets/screenshots/t2-theme-wide.png" width="220"> | <img src="../assets/screenshots/t3-inspector-trigger.png" width="220"> | <img src="../assets/screenshots/t4-inspector-align.png" width="220"> |

From 840dp the rail, the canvas and the panel stand as three columns instead of taking turns.

## Adding an image

Rules, and the command that regenerates the set, are in
[assets/screenshots/README.md](../assets/screenshots/README.md). The short version: generated or
captured, never drawn; no personal data in the frame; no cropping a defect out of sight.

---

## بالعربية

**ست وعشرون صورة للواجهة الحقيقية**، كل بكسل فيها من الشيفرة التي يشغّلها الـ APK، رسمتها اختبارات
اللقطات في التطبيق نفسه بدقّات أجهزة حقيقية — لا رسومات يدوية، ولا صور فوتوغرافية لشاشة هاتف.

| المجموعة | العدد | ماذا تُظهر |
|---|---|---|
| هاتف 1236×2196 | 12 | المشاريع، المصمم، المكوّنات، المفتّش، المعاينة، البناء، الإعدادات، المساعد، الشيفرة |
| اللوحات | 5 | المكوّنات، الطبقات، الثيم، المفتّش، المساعد |
| الوضع الداكن | 2 | المشاريع والمصمم |
| هاتف ضيّق 320dp | 3 | أصغر عرض يدعمه التخطيط |
| تابلت 840dp | 4 | ثلاثة أعمدة: الشريط واللوحة والمفتّش |

ما لا يُظهره الرسم: سلوك العتاد — استجابة اللمس، توقيت الحركة، لوحة مفاتيح حقيقية.

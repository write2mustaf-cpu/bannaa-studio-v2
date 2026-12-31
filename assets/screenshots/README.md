# Screenshots — لقطات الشاشة

Twenty-six images of the real interface, at real device resolutions.

## Where they come from

They are **renders of the app's own Compose tree**, produced by the app's screenshot tests:
`StoreShotsPhoneTest`, `StoreShotsTabletTest`, `StoreShotsDarkTest`, `StoreShotsNarrowTest` and
`PanelShotsTests`. The window is drawn into a bitmap at the resolution of the device profile under
test — 1236×2196 for a 412×732dp phone at xxhdpi, 1260×2241 for an 840dp tablet, 640×1280 for a
320dp phone — and written to PNG.

To regenerate them:

```bash
cd android
./gradlew :app:testDebugUnitTest -Dm3e.shots=/tmp/shots \
  --tests 'ai.m3ecanvas.StoreShots*' --tests 'ai.m3ecanvas.PanelShotsTests'
```

Nothing is written unless `-Dm3e.shots` is set, so a normal test run stays clean.

If you have no JDK on the machine you are reading this from, run the **Screenshots** workflow from the
Actions tab instead (`workflow_dispatch`): it renders the set you pick and attaches the PNGs as a
downloadable artifact. It never writes to the repository.

## What they are not

They are not hand-drawn mockups: every pixel comes from the same composables the APK runs. They are
also not photographs of a phone screen. What a render cannot show is hardware behaviour — touch
feedback, animation timing, a real keyboard. For that, a device capture is still needed, and none has
been taken yet.

## The images

| File | Shows | Pixels | Size |
|---|---|---|---|
| [`1-projects.png`](1-projects.png) | Projects — live thumbnails, search, create | 1236×2196 | 181 KB |
| [`2-designer.png`](2-designer.png) | Designer — three phone frames, alignment guides, dashed action arrows | 1236×2196 | 139 KB |
| [`3-parts.png`](3-parts.png) | Parts panel — the component shelf | 1236×2196 | 143 KB |
| [`4-inspector.png`](4-inspector.png) | Inspector — position, size and appearance | 1236×2196 | 143 KB |
| [`5-preview-home.png`](5-preview-home.png) | Preview — a screen at full size | 1236×2196 | 156 KB |
| [`6-preview-cooking.png`](6-preview-cooking.png) | Preview — a running timer | 1236×2196 | 94 KB |
| [`7-build.png`](7-build.png) | Build — the in-app APK builder and its log | 1236×2196 | 196 KB |
| [`8-settings.png`](8-settings.png) | Settings | 1236×2196 | 183 KB |
| [`8b-settings-night.png`](8b-settings-night.png) | Settings — dark theme | 1236×2196 | 183 KB |
| [`9-welcome.png`](9-welcome.png) | Welcome | 1236×2196 | 223 KB |
| [`10-assistant.png`](10-assistant.png) | Assistant — endpoint, model, prompt | 1236×2196 | 127 KB |
| [`11-code.png`](11-code.png) | Code — what the studio writes | 1236×2196 | 52 KB |
| [`p1-parts.png`](p1-parts.png) | Panel: parts | 1236×2196 | 109 KB |
| [`p2-layers.png`](p2-layers.png) | Panel: layers | 1236×2196 | 135 KB |
| [`p3-theme.png`](p3-theme.png) | Panel: theme | 1236×2196 | 185 KB |
| [`p4-inspector.png`](p4-inspector.png) | Panel: inspector | 1236×2196 | 135 KB |
| [`p5-assistant.png`](p5-assistant.png) | Panel: assistant | 1236×2196 | 124 KB |
| [`d1-designer.png`](d1-designer.png) | Designer — dark theme | 824×1784 | 95 KB |
| [`d2-projects.png`](d2-projects.png) | Projects — dark theme | 824×1784 | 77 KB |
| [`n1-projects-320.png`](n1-projects-320.png) | Projects at 320dp | 640×1280 | 77 KB |
| [`n2-build-320.png`](n2-build-320.png) | Build at 320dp | 640×1280 | 106 KB |
| [`n3-settings-320.png`](n3-settings-320.png) | Settings at 320dp | 640×1280 | 95 KB |
| [`t1-designer-wide.png`](t1-designer-wide.png) | Tablet — designer, three columns | 1260×2241 | 352 KB |
| [`t2-theme-wide.png`](t2-theme-wide.png) | Tablet — theme | 1260×2241 | 352 KB |
| [`t3-inspector-trigger.png`](t3-inspector-trigger.png) | Tablet — inspector, trigger | 1260×2241 | 253 KB |
| [`t4-inspector-align.png`](t4-inspector-align.png) | Tablet — inspector, alignment | 1260×2241 | 366 KB |

The four tablet images were scaled to 50% (from 2520×4482) to keep the repository light; nothing else
was altered.

## Rules for new images

- Generated from the app's own tests, or captured on a device — never drawn by hand.
- No personal data in the frame: no names, phone numbers, or assistant keys.
- Do not crop out a defect to make a screen look better. If the interface has a flaw, the screenshot
  is how it gets noticed.
- Run `./scripts/verify.sh` before opening the pull request; it checks every link.

---

## بالعربية

**ست وعشرون صورة للواجهة الحقيقية** بدقّات أجهزة حقيقية: 1236×2196 لهاتف 412×732dp، و640×1280 لهاتف
320dp، و1260×2241 لتابلت 840dp.

**من أين جاءت**: من رسم شجرة Compose نفسها التي يشغّلها التطبيق، عبر اختبارات اللقطات في
`app/src/test` (`StoreShots*` و`PanelShotsTests`). الأمر في الأعلى يعيد إنتاجها. لا تُكتب أي صورة
إن لم يُمرَّر `-Dm3e.shots`.

**ما ليست**: ليست رسومات يدوية، وليست صورًا فوتوغرافية لشاشة هاتف. ما لا يُظهره الرسم هو سلوك
العتاد — استجابة اللمس وتوقيت الحركة ولوحة مفاتيح حقيقية. لذلك تبقى لقطة الجهاز مطلوبة، ولم تُؤخذ بعد.

**قواعد الصور الجديدة**: من اختبارات التطبيق أو من جهاز، بلا بيانات شخصية، وبلا قصّ عيب موجود،
وبعد تشغيل `./scripts/verify.sh`.

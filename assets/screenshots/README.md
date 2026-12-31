# Screenshots — لقطات الشاشة

This folder is empty on purpose. The front page says so instead of showing a drawing and calling it
a screenshot.

## What belongs here

Real captures from a real device running the APK published in
[Releases](https://github.com/write2mustaf-cpu/bannaa-studio-v2/releases). Not mockups, not renders,
not screenshots of a design file.

| Suggested name | What it must show |
|---|---|
| `designer.png` | the designer open with a project, the parts rail and the inspector visible |
| `preview.png` | preview mode on a template screen |
| `inspector.png` | the properties panel with a part selected |
| `build-log.png` | the builder running, with real log lines |
| `built-apk.png` | the result screen after a build finished |

## How to add them

1. Install the published APK.
2. Capture at the phone's native resolution, portrait, with no notifications in the status bar.
3. Save as PNG, keep the file under about 500 KB.
4. Add the image here and reference it from the [front page](../../README.md#screenshots) and
   [docs/README.ar.md](../../docs/README.ar.md).
5. Run `./scripts/verify.sh` before opening the pull request — it checks that every link resolves.

## Rules

- The capture must come from the released APK, not from a development build with unfinished parts.
- Do not crop out a defect to make a screen look better. If the interface has a flaw, the screenshot
  is how it gets noticed.
- No personal data in the frame: no names, phone numbers, or assistant keys.

---

## بالعربية

هذا المجلد فارغ قصدًا: الصفحة الرئيسية تقول ذلك بدل أن تعرض رسمًا وتسمّيه لقطة شاشة.

اللقطة المقبولة: من جهاز حقيقي، للتطبيق المنشور نفسه في صفحة الإصدارات، بلا بيانات شخصية في الإطار،
وبلا قصّ لعيب موجود. الأسماء المقترحة والخطوات في الجدول أعلاه.

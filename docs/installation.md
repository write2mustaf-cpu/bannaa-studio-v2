# Installation — التركيب

## Requirements

| Requirement | Value |
|---|---|
| Android version | 10 (API 29) or newer |
| Free space | about 20 MB for the app, plus room for the APKs you build |
| Network | not required for design, preview or build |
| Account | none |

## Download

| Source | File |
|---|---|
| [Latest release](https://github.com/write2mustaf-cpu/bannaa-studio-v2/releases/latest) | the current APK, attached to the release page |
| Repository | [`dist/bannaa-studio-1.17.0.apk`](../dist/bannaa-studio-1.17.0.apk) |
| Previous | [`dist/bannaa-studio-1.16.0.apk`](../dist/bannaa-studio-1.16.0.apk) |

## Verify the file first

```bash
sha256sum bannaa-studio-1.17.0.apk
# f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814
```

If the line differs, the download is not the file that was published. Download it again rather than
installing it. The full checksum table, including older versions, is in [releases.md](releases.md).

## Install on the phone

1. Copy the APK to the phone, or download it there directly.
2. Open it. Android will refuse at first if the source is not allowed: Settings → Apps → Special
   access → Install unknown apps → allow for the app you are installing from (Files, Chrome, …).
3. Confirm the install.
4. The app appears as **بنّاء ستوديو**.

The app itself asks for `REQUEST_INSTALL_PACKAGES`. That is not for itself — it is what lets the
studio install the APKs *you* build inside it.

## Permissions and what they are for

| Permission | Why |
|---|---|
| `INTERNET` | only to reach the assistant endpoint you configure |
| `REQUEST_INSTALL_PACKAGES` | to install the APK you built |
| `POST_NOTIFICATIONS` | to show build progress |

No permission is requested for contacts, location, camera, microphone, storage-wide access, or
phone state.

## First run

| Step | What happens |
|---|---|
| 1 | The project list opens. If it is empty, choose **new project**. |
| 2 | Pick one of the six templates, or start from an empty canvas. |
| 3 | The designer opens with the parts rail, the canvas and the inspector. |
| 4 | The assistant is optional; it needs an endpoint and a key before it can be used. |

## Updating

Installing a newer APK over an installed copy works **when both were signed with the same key**.
Android refuses an update signed by a different key, and the only remedy is to uninstall the old app
first — which deletes its projects, so export them first.

No signing key is stored in this repository, so a build made by someone else will not update over
yours. See [releases.md](releases.md).

## Uninstalling

Uninstalling removes the app and its project database. Export the projects you want to keep first.

## If something goes wrong

| Symptom | Cause | What to do |
|---|---|---|
| "App not installed" | the file was signed by another key, or the download is truncated | check the SHA-256 above, uninstall the old copy, install again |
| "Blocked by Play Protect" | the APK is not distributed through Play | confirm the install; verify the checksum first |
| The build never finishes | the `:builder` process was killed by the system | keep the app in the foreground while building, then retry |
| The assistant answers with an error | endpoint address, key, or model name | check all three in the assistant panel |

More questions: [faq.md](faq.md). Reporting a problem:
[the issue tracker](https://github.com/write2mustaf-cpu/bannaa-studio-v2/issues) — and for anything
security-related, [SECURITY.md](../SECURITY.md) instead.

---

## بالعربية — ملخّص

1. **المتطلبات**: أندرويد 10 فأحدث، ولا حاجة لشبكة ولا لحساب.
2. **نزّل** الـ APK من صفحة الإصدارات أو من `dist/`.
3. **تحقّق** من البصمة `sha256sum` قبل التركيب.
4. **اسمح** بالتركيب من المصدر عند الطلب، ثم ثبّت.
5. **التحديث** فوق نسخة مثبّتة يعمل إن كان مفتاح التوقيع نفسه؛ وإلا يلزم حذف القديم — صدّر مشاريعك أولًا.
6. **الأذونات** ثلاثة فقط: الإنترنت للمساعد، تركيب الحزم لما تبنيه، والإشعارات لتقدّم البناء.

# الفروع والوسوم · Branches & Tags

<div dir="rtl">

## لماذا هذا الملف

المستودع الأصلي كان فيه فرع لكل جولة عمل، وبقيت الفروع بعد الدمج. هنا السياسة الجديدة، وسجل
الفروع القديمة بأسماء التزاماتها، حتى لا يضيع أثرها.

## السياسة

| النوع | التسمية | العمر |
|---|---|---|
| العمل اليومي | `fix/…` · `feat/…` · `docs/…` · `tr/…` · `chore/…` | يُحذف بعد الدمج |
| الإصدار | وسم `vX.Y.Z` على `main` | دائم |
| الإصلاح العاجل | `hotfix/x.y.z` من الوسم | يُحذف بعد الدمج والوسم |

* `main` محمي: لا دفع مباشر، ولا `force push`، ولا حذف.
* كل تغيير يمرّ بطلب سحب، والفحوص يجب أن تنجح قبل الدمج.
* فرع واحد لكل غرض. لا يُعاد استخدام فرع بعد الدمج.
* الفروع القديمة لا تُحذف جماعيًا؛ تُترك حتى تنتهي، ويُذكر سبب تركها.

## الفروع التي بقيت من المستودع الأصلي

هذه الفروع كانت جولات عمل دُمجت في `main`. محتواها كله موجود في `main` وفي الوسوم المقابلة،
ولذلك لم تُنسخ كفروع في هذا المستودع — نُسخت كتاريخ كامل داخل `main` والوسوم.

| الفرع | آخر التزام | الحالة |
|---|---|---|
| `android-in-android-source` | `c25e1191f9898a3f4d5684ae1b1f0e5302904f71` | مدموج · لقطة أقدم |
| `docs-match-the-code` | `8fbc5555efec93b95be66dea234e6d20e6b5402f` | مدموج · لقطة أقدم |
| `v1.14.2-bundled-fonts-and-templates` | `71dbea3168a3cd48c0bf073b5a8572e161e4cede` | مدموج · يقابل `v1.14.2` |
| `v1.14.3-repairs` | `e6c0e753e3d275fb24c2c0b3f242248d57e7c406` | مدموج · يقابل `v1.14.3` |
| `v1.14.4-layout` | `567d280687bbc57cfaf27be046ea39dfb122d24b` | مدموج · يقابل `v1.14.4` |
| `v1.15.0-r8` | `18097b76d60b5c1eafb9def85fa18f6b476a9258` | مدموج · يقابل `v1.15.0` |
| `v1.16.0-libraries` | `d403e86dc17334eafde4e804af60dea81f7e8b08` | مدموج · يقابل `v1.16.0` |
| `v1.17.0-libraries-screen` | `2781ef2a64e50ebaac86573c88558d0cf70ed123` | مدموج · نفس شجرة `v1.17.0` |

لم يُحذف شيء من المستودع الأصلي؛ هو باقٍ كما هو، وهذه الفروع موجودة فيه لمن يحتاج أثرها.

</div>

---

## English

### Why this file

The source repository kept one branch per round of work, and the branches outlived the merges. This
file records the new policy and the old branches with their commit ids, so nothing is lost.

### Policy

| Kind | Naming | Lifetime |
|---|---|---|
| Daily work | `fix/…` · `feat/…` · `docs/…` · `tr/…` · `chore/…` | deleted after merge |
| Release | tag `vX.Y.Z` on `main` | permanent |
| Urgent fix | `hotfix/x.y.z` from the tag | deleted after merge and tag |

* `main` is protected: no direct pushes, no force push, no deletion.
* Every change goes through a pull request, and checks must pass before merge.
* One branch per purpose; a merged branch is not reused.
* Old branches are not mass-deleted; they are left to finish their life with a recorded reason.

### Branches carried over from the source repository

These were rounds of work already merged into `main`. All of their content lives in `main` and in the
matching tags, so they were not recreated as branches here — the full history was copied instead.

| Branch | Last commit | State |
|---|---|---|
| `android-in-android-source` | `c25e1191f9898a3f4d5684ae1b1f0e5302904f71` | merged · older snapshot |
| `docs-match-the-code` | `8fbc5555efec93b95be66dea234e6d20e6b5402f` | merged · older snapshot |
| `v1.14.2-bundled-fonts-and-templates` | `71dbea3168a3cd48c0bf073b5a8572e161e4cede` | merged · matches `v1.14.2` |
| `v1.14.3-repairs` | `e6c0e753e3d275fb24c2c0b3f242248d57e7c406` | merged · matches `v1.14.3` |
| `v1.14.4-layout` | `567d280687bbc57cfaf27be046ea39dfb122d24b` | merged · matches `v1.14.4` |
| `v1.15.0-r8` | `18097b76d60b5c1eafb9def85fa18f6b476a9258` | merged · matches `v1.15.0` |
| `v1.16.0-libraries` | `d403e86dc17334eafde4e804af60dea81f7e8b08` | merged · matches `v1.16.0` |
| `v1.17.0-libraries-screen` | `2781ef2a64e50ebaac86573c88558d0cf70ed123` | merged · same tree as `v1.17.0` |

Nothing was deleted from the source repository; it remains exactly as it was, and these branches are
still there for anyone who needs them.

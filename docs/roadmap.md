# Roadmap — خطة الطريق

What is planned, what is refused, and why. Nothing on this page is a promise of a date.

## Where this copy stands

This repository is an independent copy of Bannaa Studio taken at the app's `v1.17.0` commit. The
application code in `android/` and the APKs in `dist/` are the original files, byte for byte —
`git diff <source-commit>..HEAD -- android dist` returns nothing.

The upstream project has published later versions since that commit. Porting them is **not** done
here, and will not be done silently: it changes application files, and it needs an explicit decision
from the maintainer.

## Next

| Item | Why it matters | State |
|---|---|---|
| **Port the later app releases** | this copy stops at 1.17.0 while upstream moved on | waiting on the maintainer's word |
| **A device capture** | the 26 screenshots are renders of the real Compose tree; only a device shows touch and animation | needs a phone and ten minutes |
| **A signing key in CI** | the release workflow builds a signed APK only when the key secrets exist, and refuses the debug key | needs `M3E_KEYSTORE_BASE64` and the two passwords |
| **A store listing** | the app builds APKs but is not published anywhere | needs the key above, and screenshots at store sizes |
| **Dependency maintenance** | Dependabot keeps opening updates for the build tooling; each needs a build run before it lands | open pull requests |

## Not planned

| Refused | Reason |
|---|---|
| A cloud build service | the point of this app is that the APK is built on the phone; a server would remove the reason it exists |
| Accounts, sign-in, sync | there is nothing to sync and nothing to sign into; adding a login adds an attack surface and a reason to collect data |
| Analytics, crash reporting, advertising identifiers | the privacy table in [features.md](features.md) is a claim the code keeps, and telemetry would break it |
| A WebView, or a web build of the designer | the studio is native; a web shell would be a different product |
| A second documentation site (GitHub Pages) | the markdown already renders on GitHub; a second copy is a second thing to keep in sync, and its links would break differently |
| Feature claims without a test or a device run | [verification.md](verification.md) records what was proven; a claim without evidence is how projects lie |

## How to change this list

Open an issue with the [feature request template](../.github/ISSUE_TEMPLATE/feature_request.yml) and
describe the problem, not only the solution. A problem that can be reproduced is worth more than a
feature that can be described.

Small, testable steps land faster than redesigns. [CONTRIBUTING.md](../CONTRIBUTING.md) says what a
change has to bring with it.

---

## بالعربية — خطة الطريق

هذه النسخة مأخوذة من التطبيق عند التزام `v1.17.0`، وملفات `android/` و`dist/` فيها هي الأصلية حرفًا
بحرف. والمشروع الأصلي نشر إصدارات أحدث بعد ذلك؛ **نقلها لا يجري هنا ولن يجري بصمت**، لأنه يغيّر
ملفات التطبيق ويحتاج قرارًا صريحًا من المطوّر.

**التالي**: نقل إصدارات التطبيق اللاحقة · لقطة جهاز حقيقية · مفتاح توقيع في CI · صفحة متجر ·
متابعة تحديثات الاعتماديات.

**غير مخطَّط، والسبب**: خدمة بناء سحابية (تُلغي سبب وجود التطبيق) · حسابات ومزامنة (لا شيء يُزامَن،
والتسجيل يضيف سطح هجوم وسببًا لجمع البيانات) · تحليلات وتتبّع (يكسر جدول الخصوصية) · WebView أو نسخة
ويب من المصمم (منتج آخر) · ادّعاء ميزة بلا اختبار أو تجربة جهاز.

# Documentation — التوثيق

The entry point for everything written about Bannaa Studio. Each document states what it covers and
what it deliberately leaves out.

## Start here

| If you want to… | Read |
|---|---|
| install the app on a phone | [installation.md](installation.md) |
| build, sign and verify it yourself | [building.md](building.md) |
| know what the app can do | [features.md](features.md) |
| understand how it is put together | [architecture.md](architecture.md) |
| find where a piece of code lives | [source-map.md](source-map.md) |
| check a download against its checksum | [releases.md](releases.md) |
| contribute a change | [../CONTRIBUTING.md](../CONTRIBUTING.md) |
| report a vulnerability | [../SECURITY.md](../SECURITY.md) |
| see what has been verified and when | [verification.md](verification.md) |
| see an app built with the builder, end to end | [../examples/temp-mail/README.md](../examples/temp-mail/README.md) |

## All documents

| Document | Contents |
|---|---|
| [installation.md](installation.md) | Download, requirements, permissions, first run, updating. |
| [building.md](building.md) | JDK and SDK requirements, Gradle tasks, signing, verification, CI release path. |
| [features.md](features.md) | The designer, preview, projects, assistant, builder, languages — feature by feature. |
| [screenshots.md](screenshots.md) | The gallery: 26 images of the real interface, with what each one shows. |
| [usage.md](usage.md) | The walkthrough: empty phone to installed APK, step by step. |
| [roadmap.md](roadmap.md) | What is next, what is refused, and why. |
| [dependencies.md](dependencies.md) | What Dependabot proposes, and why the updates wait. |
| [architecture.md](architecture.md) | Modules, data flow, and the rules the code does not break. |
| [source-map.md](source-map.md) | The code map: every folder and its entry point. |
| [releases.md](releases.md) | Versions, APK checksums, how a release is cut, the automated signed build. |
| [branches.md](branches.md) | Branch and tag policy. |
| [faq.md](faq.md) | Download, install, build and behaviour questions. |
| [verification.md](verification.md) | The verification record: what was run, what it produced, what was not tested. |
| [verification/](verification/) | The recorded SHA-256 manifests for the app tree. |
| [README.ar.md](README.ar.md) | الواجهة العربية للتوثيق. |

Outside `docs/`:

| Document | Contents |
|---|---|
| [../README.md](../README.md) | The front page. |
| [../CHANGELOG.md](../CHANGELOG.md) | Release history, quoting commit subjects unchanged. |
| [../CONTRIBUTING.md](../CONTRIBUTING.md) | How to contribute, and what "tested" has to mean. |
| [../SECURITY.md](../SECURITY.md) | Private reporting, supported versions, secret handling, the Dependabot finding. |
| [../CODE_OF_CONDUCT.md](../CODE_OF_CONDUCT.md) | Conduct. |
| [../SUPPORT.md](../SUPPORT.md) | Official channels. |
| [../PARITY.md](../PARITY.md) | The original specification record. |
| [../android/BUILD.md](../android/BUILD.md) | How the app builds an APK on the device. |
| [../android/README.md](../android/README.md) | The app-level source map. |

## Automation

Seven workflows, and what each one is allowed to do. All of them hold `contents: read` except the
release job, which needs `contents: write` to attach an APK to a release.

| Workflow | Runs on | What it does | Can it write? |
|---|---|---|---|
| [ci.yml](../.github/workflows/ci.yml) | push to `main`, every pull request | unit tests, debug APK, test reports | no |
| [docs.yml](../.github/workflows/docs.yml) | every pull request | `scripts/verify.sh`: app checksums, links, secrets | no |
| [codeql.yml](../.github/workflows/codeql.yml) | push, pull request, weekly | CodeQL analysis for Java/Kotlin | no (security-events only) |
| [dependency-review.yml](../.github/workflows/dependency-review.yml) | pull request | fails a PR that adds a vulnerable dependency | no |
| [dependency-submission.yml](../.github/workflows/dependency-submission.yml) | push to `main` | feeds the dependency graph Dependabot reads | no |
| [release.yml](../.github/workflows/release.yml) | a `v*` tag, or manually | builds a signed APK, refuses the debug key, attaches it | yes, releases |
| [screenshots.yml](../.github/workflows/screenshots.yml) | manual only | renders `assets/screenshots` and uploads them as an artifact | no |

`screenshots.yml` was verified by running it: [run 52978302196](https://github.com/write2mustaf-cpu/bannaa-studio-v2/actions/runs/52978302196)
finished `success` with artifact `screenshots-phone` (1.78 MB, 12 files), and the byte sizes matched
the local render exactly.

## Rules these documents follow

1. **No invented results.** Every number is from a run that happened; if something was not run, it
   says so.
2. **No dead links.** `./scripts/verify.sh` fails the build when a relative link does not resolve.
3. **No secrets.** No key, password or token appears in any document, ever.
4. **One claim, one place.** A fact lives in one document; the others link to it instead of copying
   it, so a correction only has to be made once.

---

## بالعربية

هذا المجلد مرجع التوثيق كاملًا. ابدأ من الجدول أعلاه حسب ما تريد:

| إن أردت… | اقرأ |
|---|---|
| تركيب التطبيق | [installation.md](installation.md) |
| البناء والتوقيع بنفسك | [building.md](building.md) |
| معرفة ما يفعله التطبيق | [features.md](features.md) |
| فهم البنية الداخلية | [architecture.md](architecture.md) |
| إيجاد موضع شيفرة معيّنة | [source-map.md](source-map.md) |
| التحقق من بصمة تنزيل | [releases.md](releases.md) |
| المساهمة | [../CONTRIBUTING.md](../CONTRIBUTING.md) |
| الإبلاغ عن ثغرة | [../SECURITY.md](../SECURITY.md) |

قواعد هذه الوثائق: لا نتيجة مخترعة، ولا رابط ميت، ولا سرّ مكتوب، وكل حقيقة في موضع واحد.

# سجل التغييرات · Changelog

<div dir="rtl">

كل صفّ في هذا الجدول **نصّ رسالة الالتزام كما هي** في تاريخ Git، لا صياغة جديدة. هذا مقصود:
السجل يجب أن يطابق ما جرى، لا أن يجمّله. التفاصيل البند-بند لما يعمل فعلًا في
[`PARITY.md`](PARITY.md)، والبصمات في [`docs/releases.md`](docs/releases.md).

</div>

Every row below is the **verbatim commit subject** from the history, not a rewrite. That is
deliberate: a changelog should match what happened, not flatter it. For item-by-item status see
[`PARITY.md`](PARITY.md); for checksums see [`docs/releases.md`](docs/releases.md).

## The app · التطبيق

| Version | Date | Change |
|---|---|---|
| [`v1.17.0`](releases/tag/v1.17.0) | 2026-12-31 | Bannaa Studio 1.17.0: the library shelf, and no switches (#7) |
| `v1.16.0` | 2026-12-31 | Bannaa Studio 1.16.0: a library switch that changes the exported project (#6) |
| `v1.15.0` | 2026-12-31 | Bannaa Studio 1.15.0: exported projects shrink, and one icon size (#5) |
| `v1.14.4` | 2026-12-31 | Bannaa Studio 1.14.4: parts stay on their screen (#4) |
| `v1.14.3` | 2026-12-31 | Bannaa Studio 1.14.3: templates out, "open" explains itself, and a plan (#3) |
| `v1.14.2` | 2026-12-31 | Bannaa Studio 1.14.2: twenty-one bundled typefaces, and the six templates back (#1) |
| `v1.14.0` | 2026-12-30 | Bannaa Studio 1.14.0: one colour for the whole interface, and a finger-sized target |
| `v1.13.0` | 2026-12-30 | Bannaa Studio 1.13.0: fix the controls that lied |
| `v1.12.0` | 2026-12-30 | Bannaa Studio 1.12.0: position, margins, padding, border, shadow and font in the inspector |
| `v1.11.0` | 2026-12-30 | Bannaa Studio 1.11.0: Hindi and Japanese, complete |
| `v1.10.0` | 2026-12-30 | Bannaa Studio 1.10.0: layers panel (search, tree, drag, lock, rename, duplicate), recents, and lint made runnable |
| `v1.9.0` | 2026-12-30 | Bannaa Studio 1.9.0: provider marks, a shared header, and LM Studio on a phone |
| `v1.8.0` | 2026-12-30 | Bannaa Studio 1.8.0: the install dialog, the assistant's words, the tamper check |
| `v1.7.0` | 2026-12-30 | Bannaa Studio 1.7.0: Russian, the flag, and the exit at the end of the strip |
| `v1.6.0` | 2026-12-30 | Bannaa Studio 1.6.0: a native Android studio that builds its own APKs |

Documentation commits in the same history: "docs: issue forms, PR template, CONTRIBUTING and a
source map in the README", "docs: keep one BUILD.md, in the module that it describes",
"Docs: say what the in-app builder actually does (#2)".

## This repository · هذا المستودع

The independent copy starts at the app's `v1.17.0` commit (`3a0f609`). Everything below changes the
repository only; no file under `android/` or `dist/` is touched.

| Date | Change |
|---|---|
| 2026-12-31 | docs: a bilingual front page, brand assets, and a real map of the code |
| 2026-12-31 | ci: least-privilege workflows, Dependabot, and a script for the repo settings |
| 2026-12-31 | fix: use curl's own stdin flag, and record the settings that were applied |
| 2026-12-31 | chore: verification scripts, docs check, funding links, editor and attribute files |
| 2026-12-31 | ci: a signed release workflow that refuses the debug key, and grouped Dependabot |
| 2026-12-31 | docs: an English front page with badges, a documentation index, and a screenshots folder that says it is empty |
| 2026-12-31 | docs: 26 screenshots of the real interface, rendered by the app's own screenshot tests |
| 2026-12-31 | docs: a usage walkthrough and a roadmap that says what is refused |
| 2026-12-31 | ci: the actions group moved to its current majors — checkout v7, setup-java v6, codeql v4 |
| 2026-12-31 | ci: a manual Screenshots workflow, so the gallery can be rebuilt without a local JDK |
| 2026-12-31 | docs: what Dependabot proposes, and why six updates are held

## How a release is recorded · كيف يُسجَّل إصدار

1. `vX.Y.Z` tag on `main`, after green tests and a verified build.
2. A release page with the APK attached and its SHA-256 in the body.
3. A row added to the table above, quoting the commit subject unchanged.

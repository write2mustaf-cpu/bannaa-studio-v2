# Dependencies — الاعتماديات

What is pinned, what Dependabot proposes, and why some updates sit open instead of merging.

## The rule that shapes this page

The application files in `android/` and the APKs in `dist/` are copied from the original project and
kept byte-for-byte. A dependency bump edits `android/gradle/*.toml` or the Gradle wrapper — which is
an application file. So the rule and the updates pull in opposite directions, and the rule wins until
the maintainer says otherwise.

## What Dependabot proposes, and the state of each

| Open pull request | What it changes | State |
|---|---|---|
| #12 `org.json:json` 20240303 → 20261213 | a JSON parser used by the build | open, waiting |
| #8 `org.json:json` 20240303 → 20260719 | the same, an earlier target | open, superseded by #12 |
| #11 Gradle wrapper 8.14.3 → 9.9.4 | the build tool itself | open, waiting — a wrapper major is a build change, not a version bump |
| #10 `bouncycastle:bcpkix-jdk18on` 1.78.1 → 1.87 | certificate handling used when signing | open, waiting |
| #9 the Kotlin group, 7 updates | compiler and standard library | open, waiting — a compiler major needs the whole test suite |
| #7 the AndroidX group, 3 updates | Compose and friends | open, waiting |

## Why they are not merged here

1. They edit application files, which this copy holds fixed.
2. Each one needs a build and the 324-test suite run before it lands, and a passing CI run is not the
   same as a build that produces a working APK.
3. A wrapper or compiler major can change the produced `dex` — that is a release decision.

## How to apply one

On a machine with JDK 17 and the Android SDK:

```bash
cd android
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
```

Then install the debug APK and open a project, a preview and a build. A green test run alone does not
prove the builder still signs.

## The 30 Dependabot alerts

They all point at `android/settings.gradle.kts` and the build tooling it declares — not at anything
shipped inside the APK. [SECURITY.md](../SECURITY.md) explains what that means and what it does not.

## Reporting

A vulnerable dependency that is actually shipped belongs in a private report:
[SECURITY.md](../SECURITY.md). Not in a public issue.

---

## بالعربية — الاعتماديات

ملفات التطبيق في `android/` منسوخة من المشروع الأصلي وثبتة بايتًا ببايت، وتحديث أي اعتمادية يعدّل
`android/gradle/*.toml` أو غلاف Gradle — أي ملف تطبيق. لذلك تنتظر التحديثات الستة المفتوحة (#7، #8،
#9، #10، #11، #12) قرارًا صريحًا، وليس إهمالًا.

ولكل واحد منها يلزمه بناء وتشغيل الاختبارات الـ324، ثم تركيب الـ APK والتأكد أن الباني ما زال يوقّع
ويُنتج ملفًا صالحًا. تشغيل CI أخضر لا يكفي وحده.

والتنبيهات الثلاثون كلها في `android/settings.gradle.kts` وأدوات البناء، وليس في شئ يُشحن داخل الـ APK.

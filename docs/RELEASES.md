# الإصدارات والتنزيلات · Releases & Downloads

<div dir="rtl">

## سياسة الإصدار

* الوسم `vX.Y.Z` هو الإصدار. لا وسم بلا بناء ناجح واختبارات خضراء.
* لا يُنشر إصدار قبل التحقق من سلامته: اختبارات، ثم بناء، ثم قراءة الـ APK مرة أخرى، ثم بصمة
  SHA-256 معلنة.
* رقم `versionCode` يزيد واحدًا مع كل إصدار ولا يُعاد استخدامه أبدًا، لأن التحديث فوق المثبَّت
  يعتمد عليه.

## الإصدار الحالي

| الحقل | القيمة |
|---|---|
| الاسم | 1.17.0 |
| versionCode | 29 |
| معرّف الحزمة | `ai.m3ecanvas.app` |
| minSdk | 29 (أندرويد 10) |
| targetSdk | 36 |
| الوسم | [`v1.17.0`](../releases/tag/v1.17.0) |

## الملفات الجاهزة في `dist/`

| الملف | الحجم | SHA-256 |
|---|---|---|
| `bannaa-studio-1.17.0.apk` | 8,894,522 بايت | `f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814` |
| `bannaa-studio-1.16.0.apk` | 8,822,438 بايت | `2bc685e90234fd4bb8d9db50c09f6c25c28a705447a61ace2ebef2260b8a17c0` |

تحقّق قبل التركيب:

```bash
sha256sum -c <<'EOF'
f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814  bannaa-studio-1.17.0.apk
EOF
```

## سجل الوسوم

| الوسم | التاريخ |
|---|---|
| `v1.17.0` | 2026-12-31 |
| `v1.16.0` | 2026-12-31 |
| `v1.15.0` | 2026-12-31 |
| `v1.14.4` | 2026-12-31 |
| `v1.14.3` | 2026-12-31 |
| `v1.14.2` | 2026-12-31 |
| `v1.14.0` | 2026-12-30 |
| `v1.13.0` | 2026-12-30 |
| `v1.12.0` | 2026-12-30 |
| `v1.11.0` | 2026-12-30 |
| `v1.10.0` | 2026-12-30 |
| `v1.9.0` | 2026-12-30 |
| `v1.8.0` | 2026-12-30 |
| `v1.7.0` | 2026-12-30 |
| `v1.6.0` | 2026-12-30 |

كل الوسوم موجودة في هذا المستودع بتاريخها الكامل. التفاصيل البند-بند لما يعمل وما لم يُختبر في
[`PARITY.md`](../PARITY.md).

## كيف يُصنع إصدار

1. اختبارات خضراء: `./gradlew :app:testDebugUnitTest`.
2. بناء موقّع: `./gradlew :app:assembleRelease` (يحتاج `keystore.properties` أو متغيرات `M3E_*`).
3. تحقّق من التوقيع: `apksigner verify --print-certs app-release.apk`.
4. احسب البصمة، وأضفها إلى الجدول أعلاه.
5. وسم: `git tag -s vX.Y.Z && git push origin vX.Y.Z`.
6. أنشئ صفحة إصدار، وأرفق الـ APK، وأعلن في [قناة التحديثات](https://t.me/SourceForging).

### البناء الآلي للتوقيع

`.github/workflows/release.yml` يبني APK موقّعًا عند دفع وسم `v*` ويرفعه إلى صفحة الإصدار. يحتاج
ثلاثة أسرار في `Settings → Secrets and variables → Actions`:

| السرّ | ما هو |
|---|---|
| `M3E_KEYSTORE_BASE64` | ملف `.jks` مُرمَّزًا بـ base64 (`base64 -w0 release.jks`) |
| `M3E_STORE_PASSWORD` | كلمة سر المخزن |
| `M3E_KEY_PASSWORD` | كلمة سر المفتاح |

**بلا هذه الأسرار لا يبني السير العمل شيئًا**، ويُظهر تحذيرًا واضحًا بدلًا من إنتاج ملف موقّع
بمفتاح التصحيح يوهم بأنه إصدار. وإن بُني الملف، يتحقق السير من الشهادة ويفشل إن كانت شهادة تصحيح.
لا تُكتب أي كلمة سر في ملف داخل المستودع.

</div>

---

## English

### Release policy

* The tag `vX.Y.Z` **is** the release. No tag without a green build and green tests.
* Nothing ships before verification: tests, then a build, then re-reading the APK, then a published
  SHA-256.
* `versionCode` increases by one per release and is never reused — updating over an installed copy
  depends on it.

### Current release

| Field | Value |
|---|---|
| Name | 1.17.0 |
| versionCode | 29 |
| Package id | `ai.m3ecanvas.app` |
| minSdk | 29 (Android 10) |
| targetSdk | 36 |
| Tag | [`v1.17.0`](../releases/tag/v1.17.0) |

### Ready-made files in `dist/`

| File | Size | SHA-256 |
|---|---|---|
| `bannaa-studio-1.17.0.apk` | 8,894,522 bytes | `f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814` |
| `bannaa-studio-1.16.0.apk` | 8,822,438 bytes | `2bc685e90234fd4bb8d9db50c09f6c25c28a705447a61ace2ebef2260b8a17c0` |

Verify before installing:

```bash
sha256sum -c <<'EOF'
f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814  bannaa-studio-1.17.0.apk
EOF
```

### The automated signed build

`.github/workflows/release.yml` builds a signed APK when a `v*` tag is pushed, and attaches it to the
release page. It needs three repository secrets (`Settings → Secrets and variables → Actions`):

| Secret | What it is |
|---|---|
| `M3E_KEYSTORE_BASE64` | the `.jks` file, base64-encoded (`base64 -w0 release.jks`) |
| `M3E_STORE_PASSWORD` | the store password |
| `M3E_KEY_PASSWORD` | the key password |

**Without them the workflow builds nothing**, and prints a clear warning rather than producing a
debug-signed file that looks like a release. When it does build, it verifies the certificate and
fails if the signer is the debug key. No password is ever written into a file in this repository.

### Tag history

| Tag | Date |
|---|---|
| `v1.17.0` | 2026-12-31 |
| `v1.16.0` | 2026-12-31 |
| `v1.15.0` | 2026-12-31 |
| `v1.14.4` | 2026-12-31 |
| `v1.14.3` | 2026-12-31 |
| `v1.14.2` | 2026-12-31 |
| `v1.14.0` | 2026-12-30 |
| `v1.13.0` | 2026-12-30 |
| `v1.12.0` | 2026-12-30 |
| `v1.11.0` | 2026-12-30 |
| `v1.10.0` | 2026-12-30 |
| `v1.9.0` | 2026-12-30 |
| `v1.8.0` | 2026-12-30 |
| `v1.7.0` | 2026-12-30 |
| `v1.6.0` | 2026-12-30 |

All tags exist in this repository with their full history. For item-by-item status of what works and
what is untested, see [`PARITY.md`](../PARITY.md).

### How a release is cut

1. Green tests: `./gradlew :app:testDebugUnitTest`.
2. Signed build: `./gradlew :app:assembleRelease` (needs `keystore.properties` or `M3E_*` env vars).
3. Verify the signature: `apksigner verify --print-certs app-release.apk`.
4. Compute the checksum and add it to the table above.
5. Tag: `git tag -s vX.Y.Z && git push origin vX.Y.Z`.
6. Create the release page, attach the APK, and announce it on the
   [updates channel](https://t.me/SourceForging).

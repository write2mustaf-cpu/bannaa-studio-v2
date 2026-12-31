# الأسئلة الشائعة · FAQ

<div dir="rtl">

### ما هذا التطبيق؟

استوديو تصميم على الهاتف: ترسم شاشات Material 3 Expressive، تعاينها، ثم تبني APK موقّعًا من
داخل التطبيق — بلا حاسوب، وبلا WebView، وبلا شبكة أثناء التصميم.

### هل يحتاج إنترنت؟

لا للتصميم ولا للمعاينة ولا للبناء. الإنترنت يُستخدم فقط إن أرسلت طلبًا إلى المساعد الذكي بمفتاحك.

### كيف أُثبّت الـ APK؟

1. نزّل `bannaa-studio-1.17.0.apk` من [`dist/`](../dist) أو من صفحة الإصدارات.
2. تحقّق من البصمة: `sha256sum bannaa-studio-1.17.0.apk` يجب أن يطابق
   `f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814`.
3. اسمح لمدير الملفات أو المتصفح بـ«تثبيت تطبيقات غير معروفة» لهذا المصدر فقط.
4. ثبّت. إن ظهر «لم يُثبَّت التطبيق» فالمثبَّت الحالي موقّع بمفتاح آخر — أزل القديم أولًا.

### هل تُحدَّث نسخة فوق أخرى بلا حذف؟

نعم، إذا كانت النسختان موقّعتين بالمفتاح نفسه. البصمة المتوقعة في هذا المستودع:
`b99a31d6…c514f2`. المفتاح الخاص لا يُرفع إلى المستودع أبدًا.

### مفتاح التوقيع الخاص بي — أين يوضع؟

في `android/keystore.properties` (متجاهَل من Git) أو في متغيرات `M3E_KEYSTORE`،
`M3E_STORE_PASSWORD`، `M3E_KEY_PASSWORD`. التفاصيل في [`android/BUILD.md`](../android/BUILD.md).

### أين يُخزَّن مفتاح المساعد الذكي؟

مشفّرًا AES-GCM في Android Keystore على جهازك. لا يُرسل إلى أي مكان غير نقطة النهاية التي
اخترتها بنفسك.

### هل يعمل بلا حساب أو تسجيل؟

نعم. لا حساب، ولا تتبّع، ولا تحليلات.

### ما صيغة المشروع؟

حزمة `.bnaa` للاستيراد والتصدير، وتُفتح بالنقر عليها بعد التثبيت. المشاريع محفوظة محليًا.

### اللغات

سبع لغات: العربية، الإنجليزية، الروسية، الهندية، اليابانية، الكورية، الصينية المبسطة. لغة الجهاز تُختار تلقائيًا عند أول تشغيل.

### البناء من المصدر لا يعمل عندي

تأكد من JDK 17، وAndroid SDK فيه `platforms;android-36` و`build-tools;36.0.0`، ثم:

```bash
cd android
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/android-sdk
./gradlew :app:testDebugUnitTest
```

إن فشل شيء، افتح مشكلة وقالبها يطلب سجل الخطأ كاملًا.

### لماذا يوجد APK داخل المستودع؟

لأن التنزيل يجب أن يكون متاحًا حتى لو تغيّرت صفحة الإصدارات، ولأن البصمة تُقارَن بما هو منشور.

### كيف أُبلغ عن ثغرة؟

ليس في المشكلات العامة. اقرأ [`SECURITY.md`](../SECURITY.md).

</div>

---

## English

### What is this app?

A design studio on the phone: draw Material 3 Expressive screens, preview them, then build a signed
APK from inside the app — no computer, no WebView, no network while designing.

### Does it need the internet?

Not for designing, previewing, or building. The network is used only when you send a request to the
AI assistant with your own key.

### How do I install the APK?

1. Download `bannaa-studio-1.17.0.apk` from [`dist/`](../dist) or the releases page.
2. Verify: `sha256sum bannaa-studio-1.17.0.apk` must equal
   `f4eb777025796693bb49afcc96583f691db592fe446ad0f364f70d5dba2d4814`.
3. Allow "install unknown apps" for that one source.
4. Install. If Android says "app not installed", the installed copy is signed with a different key —
   uninstall it first.

### Do updates install over the existing app?

Yes, when both builds carry the same signing key. The expected digest in this repository is
`b99a31d6…c514f2`. The private key is never committed.

### Where does my signing key go?

`android/keystore.properties` (git-ignored) or `M3E_KEYSTORE`, `M3E_STORE_PASSWORD`,
`M3E_KEY_PASSWORD`. See [`android/BUILD.md`](../android/BUILD.md).

### Where is the assistant API key stored?

AES-GCM encrypted in the Android keystore on your device. It is sent nowhere except the endpoint you
configure yourself.

### Account or sign-up?

None. No account, no tracking, no analytics.

### Project format

A `.bnaa` package for import/export, opened by a tap once the app is installed. Projects are stored
locally.

### Languages

Seven: Arabic, English, Russian, Hindi, Japanese, Korean, Simplified Chinese. The device language is picked on first launch.

### Building from source fails

Check JDK 17 and an Android SDK with `platforms;android-36` and `build-tools;36.0.0`, then:

```bash
cd android
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/android-sdk
./gradlew :app:testDebugUnitTest
```

If it still fails, open an issue — the template asks for the full log.

### Why is there an APK inside the repository?

So the download survives even if the releases page changes, and so the published checksum can be
compared against something in-tree.

### How do I report a vulnerability?

Not in a public issue. See [`SECURITY.md`](../SECURITY.md).

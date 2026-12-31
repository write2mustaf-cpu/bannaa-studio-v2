# المساهمة في Bannaa Studio · Contributing

<div dir="rtl">

شكرًا لأنك هنا. هذا مشروع صغير بقيود واضحة، وأسرع طريق إلى قبول تغييرك هو أن تعرفها قبل أن تبدأ.

## قبل أن تكتب سطرًا

اقرأ ثلاثة ملفات، فهي عقد المشروع مع مستخدمه:

| الملف | لماذا |
|---|---|
| `PARITY.md` | بند بند: ما يعمل، وكيف أُثبت أنه يعمل، وما لم يُختبر بعد |
| `android/STATUS.md` | تاريخ الجولات: ما فعلته كل جولة، وما تأجّل ولماذا |
| `android/BUILD.md` | كيف يُبنى APK داخل الجهاز، خطوة بخطوة |

القيد الأول الذي لا يُفاوَض عليه: **تطبيق أندرويد أصلي 100%**. لا WebView، لا ملفات ويب، لا
`assets/*.html`، لا شاشة تُرسم بـ HTML. كل بكسل يُرسم بـ Jetpack Compose.

## 1. جهّز البيئة

تحتاج JDK 17 وما فوق، وAndroid SDK فيه platform 36 وbuild-tools 36.

```bash
git clone https://github.com/write2mustaf-cpu/bannaa-studio-v2.git
cd bannaa-studio/android

export JAVA_HOME=/path/to/jdk
export ANDROID_HOME=/path/to/android-sdk

./gradlew :app:testDebugUnitTest     # الاختبارات أولًا: 324 اختبارًا، 0 فشل
./gradlew :app:assembleDebug         # APK للتنصيب اليدوي
./gradlew :app:assembleRelease       # موقّع إن وُجد keystore.properties
```

البناء الأول يأخذ دقائق. إن توقّف عند `lint`، شغّل `./gradlew :app:lintDebug` وحده لترى السبب
كاملًا بدل رسالة المهمة المختصرة.

## 2. اختر فرعًا باسم يقول ما فيه

```bash
git switch -c fix/layer-arrows        # عطل
git switch -c feat/prompt-tab-presets # ميزة
git switch -c tr/urdu-strings         # ترجمة
git switch -c docs/contributing       # وثائق فقط
```

## 3. اكتب التغيير على طريقة هذا المشروع

**الاختبار قبل الإصلاح.** إن أصلحت زرًّا فقدّم اختبارًا يفشل قبل الإصلاح وينجح بعده. الطقم يضغط
عناصر حقيقية ويقرأ النموذج بعدها (`ui/screens/*Test.kt`، `ControlsRespondTest`)، فلا يكفي أن
يُرسم الزرّ: يجب أن يُثبت أن الضغط غيّر شيئًا في `AppModel`.

**كل نص جديد يمرّ من `core/I18n.kt`.** لا نصّ مكتوب داخل `Composable`. أضف `t(english, arabic,
russian)` ثم الترجمة الهندية واليابانية في `I18nHi.kt` / `I18nJa.kt`. `TranslationTest` تُسقط
البناء إن بقيت كلمة إنجليزية بلا ترجمة — وهذا مقصود.

**كل حقل جديد في النموذج يكون `null` افتراضيًا.** مشروع محفوظ قبل تغييرك يجب أن يُفتح ويُرسم كما
كان بالحرف. أضف اختبارًا يقرأ ملفًا قديمًا ويتأكد.

**لا مقاسات ثابتة تُخرج الهدف عن 48dp، ولا `Spacer` يعوّض `WindowInsets`.** الشاشات تُجرَّب على
320 و360 و412dp، وفي الوضعين العمودي والأفقي.

**التعليق يشرح «لماذا»، لا «ماذا».** لا تروِ التاريخ في الكود؛ التاريخ مكانه `STATUS.md`.

## 4. شغّل الفحوص قبل الدفع

```bash
./scripts/verify.sh --with-tests      # الملفات والروابط والأسرار، ثم الاختبارات
./gradlew :app:testDebugUnitTest      # يجب أن تبقى خضراء بالكامل
./gradlew :app:assembleDebug          # ثم ثبّت الـ APK على جهاز إن أمكن
```

`scripts/verify.sh` بلا `--with-tests` لا يحتاج JDK ولا SDK: يفحص بصمات ملفات التطبيق، والروابط
المحلية، وخلوّ الشجرة من المفاتيح. نفس الأمر يعمل في CI على كل طلب سحب.

إن لم تستطع تجربة شيء (جهاز، تابلت، أندرويد 10، وضع داكن)، **اكتب ذلك في الطلب**. البند غير
المُختبر يُذكر، ولا يُخفى، ولا يُدّعى نجاحه. هذا أهم بند في هذا الملف.

## 5. افتح طلب السحب

اقرأ القالب الذي يظهر تلقائيًا وأكمله، خصوصًا قسم **«ما لم تختبره»**. الطلب الذي يقول «كل شيء
يعمل» بلا دليل يُعاد كما هو.

اكتب في رسالة الالتزام السبب: `reorderPart: the up arrow moved a layer down the list` أفضل من
`fix bug`.

## 6. الوثائق جزء من التغيير

إن غيّرت ما يعد به التطبيق، حدّث `PARITY.md`. وإن كانت جولة كاملة، أضف فقرة في `STATUS.md` تقول
ما فُعل وما تأجّل. الوثيقة التي تكذب أسوأ من وثيقة غائبة.

## الثغرات الأمنية

لا تفتح مشكلة عامة لثغرة. أرسل وصفًا وإصدارًا وخطوات إعادة إنتاج إلى
`mwings740@gmail.com`، أو عبر [Telegram](https://t.me/SourceForging). تُعالَج سرًّا.
التفاصيل الكاملة والنطاق في [`SECURITY.md`](SECURITY.md).

## الترجمة

اللغات الحالية سبع: العربية، الإنجليزية، الروسية، الهندية، اليابانية، الكورية، الصينية المبسطة
(`I18nHi`, `I18nJa`, `I18nKo`, `I18nZh`). لإضافة لغة: أضف عنصرًا إلى
`Lang`، ثم خريطة `I18n<Lang>.kt` بنفس المفاتيح، ثم أضفها إلى `TranslationTest`. لا تُترجم
المصطلحات التقنية التي يراها المستخدم في أندرويد نفسه ترجمةً حرفية.

</div>

---

## Quick reference (English)

1. **Read** `PARITY.md`, `android/STATUS.md`, `android/BUILD.md` first.
2. **Hard rule:** 100% native. No WebView, no web assets, no HTML screens.
3. **Set up:** `cd android`, set `JAVA_HOME` and `ANDROID_HOME` (platform 36, build-tools 36), then
   `./gradlew :app:testDebugUnitTest` (324 tests, 0 failures) and `./gradlew :app:assembleDebug`.
   `./scripts/verify.sh` alone needs neither JDK nor SDK: it checks the app-file checksums, the
   relative links and the absence of keys, and it is the same command CI runs.
4. **Branch:** `fix/…`, `feat/…`, `tr/…`, `docs/…`.
5. **Test first:** a fix needs a test that fails before it and passes after. Tests drive real
   composables and read `AppModel` afterwards — a control that draws but changes nothing is a bug.
6. **Strings:** every new word goes through `t(en, ar, ru)` in `core/I18n.kt` plus `I18nHi.kt` and
   `I18nJa.kt`; `TranslationTest` fails the build on an untranslated word.
7. **New model fields default to `null`** so older saved projects open unchanged; add a test that
   reads an old document.
8. **Layout:** no fixed offsets, 48dp minimum targets, insets once per screen; check 320/360/412dp,
   portrait and landscape.
9. **Say what you did not test.** That section of the PR template is not decoration.
10. **Docs travel with code:** update `PARITY.md` when behaviour changes, `STATUS.md` per round.
11. **Security:** report privately to `mwings740@gmail.com`, never in a public issue — see
    [`SECURITY.md`](SECURITY.md).
12. **Conduct:** by taking part you accept the [`CODE_OF_CONDUCT.md`](CODE_OF_CONDUCT.md).
13. **Where to ask what:** [`SUPPORT.md`](SUPPORT.md) lists the official channels.

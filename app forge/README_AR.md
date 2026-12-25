# AppForge Mobile (Android Studio project)

هذا مشروع Android WebView لتشغيل واجهة AppForge على الهاتف.

## ملاحظة مهمة
هذا **مش ملف APK جاهز**؛ بيئة البناء هنا لا تحتوي على Android SDK أو Gradle، لذلك لا أستطيع إخراج APK موثوق مباشرة. المشروع جاهز للفتح في Android Studio وبناء APK منه.

## ما يلزم لكي يعمل
التطبيق يفتح خادم AppForge الذي شغّلته على الكمبيوتر أو استضفته على الإنترنت. الذكاء الاصطناعي يظل على الخادم، ولا يتم وضع مفتاح API داخل APK.

1. شغّل نسخة الكمبيوتر وفق README الخاص بها مع إعداد `AI_API_KEY`.
2. اجعل الهاتف والكمبيوتر على نفس شبكة Wi‑Fi.
3. اعرف عنوان IP المحلي للكمبيوتر، مثل `192.168.1.5`.
4. افتح تطبيق Android في Android Studio، ثم Build > Build Bundle(s) / APK(s) > Build APK(s).
5. ثبّت APK على هاتفك، وعند أول تشغيل أدخل `http://IP-الكمبيوتر:3000`.

للاستخدام خارج شبكة المنزل، انشر خادم AppForge على استضافة تدعم Node.js وادخل رابط HTTPS.

## البناء
يتطلب Android Studio حديثًا وAndroid SDK Platform 35. افتح هذا المجلد كمشروع Gradle ثم انتظر مزامنة Gradle. من Android Studio اختر:
Build > Build Bundle(s) / APK(s) > Build APK(s)

## الأمان
- لا تشارك مفتاح AI API.
- لا تستخدم خادم HTTP عام على الإنترنت؛ استخدم HTTPS.
- هذه نسخة WebView بسيطة وليست تطبيقًا أصليًا بالكامل.

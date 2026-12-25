# AppForge

> **العربية** | [English](#english)

مشروع **AppForge** يجمع بين واجهة ويب خفيفة (`HTML` / `CSS` / `JavaScript`) وغلاف تطبيق أندرويد مبني بـ Gradle (`com.appforge.studio`)، مما يجعله مناسبًا للتجربة السريعة وبناء تطبيقات الويب المدمجة داخل Android.

## المميزات الأساسية
* دمج محتوى الويب (`index.html`, `app.js`, `style.css`) داخل مشروع Android
* ملف تعريف رئيسي `AndroidManifest.xml` ونشاط بدء `MainActivity.java`
* إعدادات بناء واضحة عبر `build.gradle` و`settings.gradle` و`gradle.properties`
* قابل للتطوير والنشر عبر GitHub

## هيكل المشروع الحالي
* `app forge/build.gradle` — إعدادات البناء الرئيسية للمشروع
* `app forge/settings.gradle` — تهيئة وحدات المشروع
* `app forge/gradle.properties` — خصائص Gradle
* `app forge/README_AR.md` — ملاحظات سابقة باللغة العربية
* `app forge/app/build.gradle` — إعدادات وحدة التطبيق (`compileSdk 35`, `minSdk 23`, `targetSdk 28`, `versionName 1.0.0`)
* `app forge/app/src/main/AndroidManifest.xml` — صلاحيات ومكونات التطبيق
* `app forge/app/src/main/java/.../MainActivity.java` — نقطة الدخول البرمجية في أندرويد
* `app forge/app/src/main/assets/index.html` — الصفحة الرئيسية للواجهة
* `app forge/app/src/main/assets/app.js` — منطق الواجهة والتفاعل
* `app forge/app/src/main/assets/style.css` — تنسيقات الواجهة
* `app forge/app/src/main/res/values/styles.xml` — أنماط التطبيق

## التشغيل والتطوير
1. انسخ المستودع إلى جهازك:
 git clone https://github.com/ahmmed2011mohammed-sudo/AppForge.git

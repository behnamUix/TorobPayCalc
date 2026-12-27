# ماشین‌حساب ترب‌پی (TorobPay Calculator)

یک اپلیکیشن اندرویدی حرفه‌ای و سبک مبتنی بر **Kotlin**، **Jetpack Compose** و **WebView** برای محاسبه دقیق قیمت فروش، کارمزد و مالیات فروشگاه‌ها (سازگار با منطق تجاری ترب‌پی).

---

## 🏗️ ساختار پروژه (Project Architecture)

پروژه به صورت ماژولار و استاندارد اندروید (Clean & Modern Android Architecture) سازماندهی شده است:

```text
TorobPay/
├── app/
│   ├── build.gradle.kts          # تنظیمات بیلد ماژول اپلیکیشن (SDK 34, Min 26)
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml # تنظیمات مانیفست و اکتیویتی اصلی (با قابلیت EdgeToEdge)
│       │   ├── assets/
│       │   │   └── TorobPay.html   # رابط کاربری تحت وب (HTML/CSS/JS) با پایداری LocalStorage
│       │   ├── java/com/behnamuix/torobpay/
│       │   │   ├── MainActivity.kt  # اکتیویتی اصلی مدیریت WebView، JavaScript Bridge و مدیریت پشته برگشت
│       │   │   └── ui/theme/        # تم‌های متریال دیزاین (Color, Theme, Type)
│       │   ├── keepRules/           # قوانین R8 / Proguard
│       │   └── res/                 # منابع گرافیکی، آیکون‌ها و استایل‌ها
├── gradle/
│   ├── libs.versions.toml           # مدیریت متمرکز نسخه‌ها (Version Catalog)
│   └── wrapper/                     # Gradle Wrapper
├── handoff/                         # اسناد مرجع و بسته‌های راهنمای اولیه
└── README.md                        # مستندات پروژه
```

---

## 🚀 تکنولوژی‌ها و ویژگی‌ها

- **Kotlin & Jetpack Compose:** استفاده از مدرن‌ترین ابزارهای توسعه اندروید و قابلیت `enableEdgeToEdge`.
- **WebView Integration:** ارتباط امن جاوااسکریپت و کاتلین از طریق `@JavascriptInterface` (پل ارتباطی `AndroidCopy` جهت کپی امن مبالغ).
- **Edge-to-Edge Support:** رعایت استانداردهای انیمیشن و حاشیه‌ها (`WindowInsetsCompat`) برای ناوبری و بریدگی‌های صفحه.
- **Robust Calculations:** محاسبات دقیق مالی (کارمزد، مالیات و قیمت نهایی) با قابلیت حفظ نرخ‌ها در `LocalStorage`.

---

## 🛠️ نحوه بیلد و اجرا

برای ساخت و نصب نسخه دیباگ پروژه در ترمینال ریشه پروژه:

```bash
# ساخت نسخه Debug
./gradlew :app:assembleDebug

# اجرای تست‌های واحد
./gradlew :app:testDebugUnitTest
```

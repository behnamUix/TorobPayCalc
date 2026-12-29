# 🧮 ماشین‌حساب ترب‌پی | TorobPay Calculator

![Android](https://img.shields.io/badge/Android-34-brightgreen.svg?style=flat&logo=android)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-blue.svg?style=flat&logo=kotlin)
![Architecture](https://img.shields.io/badge/Architecture-100%25%20Jetpack%20Compose%20%2B%20MVVM-brightgreen.svg)
![License](https://img.shields.io/badge/License-MIT-green.svg)

[![Download APK](https://img.shields.io/badge/📥%20Download-TorobPayCalc.apk-success?style=for-the-badge&logo=android)](https://github.com/behnamUix/TorobPayCalc/raw/main/apk/TorobPayCalc.apk)

اپلیکیشن اندرویدی **ماشین‌حساب ترب‌پی (PayCalc)** ابزاری اختصاصی، دقیق و سریع برای فروشندگان و پذیرندگان ترب‌پی است. این برنامه ۱۰۰٪ به زبان **Kotlin** و با رابط کاربری **Jetpack Compose** و معماری **MVVM** پیاده‌سازی شده است. این ابزار به فروشندگان کمک می‌کند با وارد کردن **مبلغ خالص درخواستی (مبلغ هدف)**، نرخ **کارمزد** و **مالیات**، قیمت نهایی فروش را به‌صورت هوشمند و مطابق قوانین مالیاتی ترب‌پی محاسبه نمایند.

---

## 🌟 ویژگی‌های کلیدی (Key Features)

- ⚡ **پیاده‌سازی ۱۰۰٪ نیتیو کاتلین (Native Jetpack Compose):** بدون استفاده از WebView، کاملاً نیتیو با کارایی، انیمیشن‌ها و سرعت بالا.
- 🏗️ **معماری استاندارد MVVM:** مدیریت تک‌جهته حالت (Unidirectional Data Flow) با استفاده از `StateFlow` و `ViewModel`.
- 💰 **محاسبه معکوس دقیق قیمت فروش:** محاسبه فوری قیمت فروش نهایی بر اساس مبلغ خالص دریافتی هدف فروشنده.
- 📐 **مطابقت با فرمول‌های دقیق مالیاتی:** محاسبه تفکیک‌شده کارمزد، مالیات بر ارزش افزوده و مجموع کسورات با گرد کردن استاندارد به نزدیک‌ترین تومان.
- 📋 **کپی سریع قیمت فروش:** کپی یک‌کلیکه مبلغ فروش محاسبه‌شده (فقط ارقام انگلیسی خام) به کلیپ‌بورد دستگاه.
- 💾 **ذخیره‌سازی پایدار تنظیمات (Persistence):** ذخیره نرخ‌های کارمزد و مالیات سفارشی با `SharedPreferences` و قابلیت بازگشت به مقادیر پیش‌فرض.
- 📱 **پشتیبانی کامل از Edge-to-Edge:** تطابق هوشمند با نوارهای سیستم، ناوبری، بریدگی نمایشگر (Cutout) و صفحه‌کلید مجازی (`WindowInsetsCompat`).

---

## 🧮 منطق و فرمول‌های محاسباتی (Financial Formulas)

اگر $f$ درصد کارمزد و $t$ درصد مالیات روی کارمزد باشد:

1. **نرخ مؤثر کسورات:**
   $$\text{Effective Rate} = \left(\frac{f}{100}\right) \times \left(1 + \frac{t}{100}\right)$$

2. **مبلغ کل فروش (سقف محاسبه):**
   $$\text{Price} = \left\lceil \frac{\text{Target Net}}{1 - \text{Effective Rate}} \right\rceil$$

3. **گرد کردن کسورات و کارمزد:**
   - مجموع کسورات و کارمزد به نزدیک‌ترین تومان گرد می‌شوند (نیم تومان رو به بالا).
   - مالیات نمایشی برابر با اختلاف کل کسورات و کارمزد گردشده است تا جمع ردیف‌ها کاملاً دقیق باشد.

### 📊 نمونه محاسبات واقعی:

| خالص هدف | کارمزد ($f$) | مالیات ($t$) | قیمت فروش نهایی | مبلغ کارمزد | مبلغ مالیات | کل کسورات |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| **۵٬۲۸۴٬۵۰۰ تومان** | ۱۷٪ | ۱۰٪ | **۶٬۵۰۰٬۰۰۰ تومان** | ۱٬۱۰۵٬۰۰۰ تومان | ۱۱۰٬۵۰۰ تومان | ۱٬۲۱۵٬۵۰۰ تومان |
| **۶٬۵۰۰٬۰۰۰ تومان** | ۱۷٪ | ۱۰٪ | **۷٬۹۹۵٬۰۸۰ تومان** | ۱٬۳۵۹٬۱۶۴ تومان | ۱۳۵٬۹۱۶ تومان | ۱٬۴۹۵٬۰۸۰ تومان |
| **۶٬۵۰۰٬۰۰۰ تومان** | ۰٪ | ۱۰٪ | **۶٬۵۰۰٬۰۰۰ تومان** | ۰ تومان | ۰ تومان | ۰ تومان |

---

## 🏗️ معماری و ساختار پروژه (Architecture & Structure)

پروژه بر اساس استاندارد مدرن اندروید (AndroidX & Version Catalog) و ساختار ترکیبی (Hybrid WebView Architecture) طراحی شده است:

```text
TorobPay/
├── app/
│   ├── build.gradle.kts                   # تنظیمات بیلد ماژول برنامه (Target SDK 34, Min SDK 26)
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml        # پیکربندی مانیفست و اکتیویتی اصلی (با تنظیمات WindowInsets)
│       │   ├── assets/
│       │   │   └── TorobPay.html          # رابط کاربری تحت وب (متریک‌های visual, CSS/JS و LocalStorage)
│       │   ├── java/com/behnamuix/torobpay/
│       │   │   ├── MainActivity.kt        # مدیریت اکتیویتی، WebView، پل JavaScript و OnBackPressed
│       │   │   └── ui/theme/              # کلاس‌های تم متریال ۳ (Color, Theme, Type)
│       │   ├── keepRules/                 # قوانین نگهداری R8 / Proguard
│       │   └── res/                       # منابع گرافیکی و آیکون اختصاصی (logo.png)
├── gradle/
│   ├── libs.versions.toml                 # مدیریت متمرکز نسخه‌ها (Version Catalog)
│   └── wrapper/                           # Gradle Wrapper
├── README.md                              # مستندات کامل پروژه
```

---

## 🔧 جزئیات فنی و پیاده‌سازی کاتلین (Key Technical Highlights)

### ۱. پل ارتباطی جاوااسکریپت (JavaScript Interface)
برای انتقال امن مبلغ کپی‌شده از وب‌ویو به سیستم کلیپ‌بورد اندروید بدون امکان تزریق کد:

```kotlin
inner class CopyBridge {
    @JavascriptInterface
    fun copyPrice(value: String) {
        if (!value.matches(Regex("[0-9]{1,24}"))) return
        runOnUiThread {
            getSystemService(ClipboardManager::class.java)
                .setPrimaryClip(ClipData.newPlainText("قیمت فروش", value))
        }
    }
}
```

### ۲. مدیریت ناوبری و دکمه بازگشت (Predictive Back)
کنترل دیالوگ‌های باز در صفحه وب قبل از خروج از برنامه:

```kotlin
onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
    override fun handleOnBackPressed() {
        page.evaluateJavascript("(function(){var d=document.querySelector('dialog[open]');if(d)d.close();return !!d})()") {
            if (it != "true") finish()
        }
    }
})
```

---

## 🛠️ راهنمای بیلد و اجرای پروژه

پروژه را می‌توانید در **Android Studio** باز کرده یا از طریق خط فرمان بیلد بگیرید:

```bash
# ساخت نسخه دیباگ APK
./gradlew :app:assembleDebug

# اجرای تست‌های واحد (Unit Tests)
./gradlew :app:testDebugUnitTest
```

مسیر خروجی فایل APK دیباگ:
`app/build/outputs/apk/debug/app-debug.apk`

---

## 📄 مجوز (License)

این پروژه تحت مجوز **MIT** منتشر شده است.

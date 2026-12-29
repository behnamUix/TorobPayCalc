# 🧮 ماشین‌حساب ترب‌پی | TorobPay Calculator

![Android](https://img.shields.io/badge/Android-34-brightgreen.svg?style=flat&logo=android)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-blue.svg?style=flat&logo=kotlin)
![Architecture](https://img.shields.io/badge/Architecture-100%25%20Jetpack%20Compose%20%2B%20MVVM-brightgreen.svg)
![License](https://img.shields.io/badge/License-MIT-green.svg)

[![Download APK](https://img.shields.io/badge/📥%20Download-TorobPayCalc.apk-success?style=for-the-badge&logo=android)](https://github.com/behnamUix/TorobPayCalc/raw/main/apk/TorobPayCalc.apk)

اپلیکیشن اندرویدی **ماشین‌حساب ترب‌پی (PayCalc)** ابزاری اختصاصی، سریع و ۱۰۰٪ نیتیو (Native) برای فروشندگان و پذیرندگان ترب‌پی است. این برنامه کاملاً به زبان **Kotlin** و با رابط کاربری **Jetpack Compose** و معماری مدرن **MVVM** توسعه یافته است. این ابزار به فروشندگان کمک می‌کند با وارد کردن **مبلغ خالص درخواستی (مبلغ هدف)**، نرخ **کارمزد** و **مالیات**، قیمت نهایی فروش را به‌صورت هوشمند و مطابق قوانین مالیاتی ترب‌پی محاسبه نمایند.

---

## 🌟 ویژگی‌های کلیدی (Key Features)

- ⚡ **توسعه ۱۰۰٪ نیتیو کاتلین (Native Jetpack Compose):** بدون استفاده از WebView، با عملکرد بسیار سریع، انیمیشن‌های روان و مصرف بهینه منابع.
- 🏗️ **معماری استاندارد MVVM (Unidirectional Data Flow):** تفکیک کامل لایه‌ها (Data, Domain, UI) و مدیریت متمرکز State با `StateFlow` و `ViewModel`.
- 💰 **محاسبه معکوس دقیق قیمت فروش:** محاسبه فوری قیمت فروش پیشنهادی بر اساس مبلغ خالص هدف فروشنده.
- 📐 **مطابقت کامل با منطق مالیاتی ترب‌پی:** محاسبه تفکیک‌شده کارمزد، مالیات بر ارزش افزوده و مجموع کسورات با گرد کردن دقیق به نزدیک‌ترین تومان.
- 📋 **کپی یک‌کلیکه قیمت فروش:** کپی سریع مبلغ فروش محاسبه‌شده (فقط ارقام انگلیسی خام) به کلیپ‌بورد دستگاه جهت استفاده در درگاه یا پیام‌ها.
- 💾 **ذخیره‌سازی پایدار نرخ‌ها (Repository Pattern):** ذخیره نرخ‌های کارمزد و مالیات سفارشی در `SharedPreferences` با امکان بازگشت به مقادیر پیش‌فرض.
- 📱 **پشتیبانی از Edge-to-Edge و نوارهای سیستم:** تطابق هوشمند با نوارهای ناوبری، وضعیت، بریدگی نمایشگر (Cutout) و صفحه‌کلید مجازی (`WindowInsetsCompat`).
- 🎨 **طراحی متریال ۳ فارسی (RTL):** راست‌به‌چپ کامل، رنگ‌بندی برند ترب‌پی، فرمت سه‌رقمی اعداد و پشتیبانی از ورودی‌های فارسی، عربی و انگلیسی.

---

## 🏗️ معماری و ساختار پروژه (MVVM Architecture)

پروژه از الگوی معماری **MVVM (Model-View-ViewModel)** و اصل تک‌مسئولیتی (Single Responsibility Principle) پیروی می‌کند:

```text
com.behnamuix.torobpay/
├── data/
│   └── RatesRepository.kt           # لایه داده: مدیریت و ذخیره‌سازی نرخ‌ها در SharedPreferences
├── domain/
│   └── CalculationEngine.kt         # لایه دومین: محاسبات ریاضی، گرد کردن و فرمت اعداد
├── ui/
│   ├── MainViewModel.kt             # لایه ویومدل: مدیریت State UI و جریان داده با StateFlow
│   ├── MainScreen.kt                # صفحه اصلی برنامه با Jetpack Compose (RTL)
│   ├── RatesBottomSheet.kt          # شیت ویرایش نرخ‌ها (ModalBottomSheet)
│   ├── components/
│   │   ├── TopHeader.kt             # هدر اصلی و لوگوی برنامه
│   │   ├── HeroCard.kt              # کارت قیمت پیشنهادی فروش و کپی سریع
│   │   └── DetailsCard.kt           # کارت جزئیات تسویه (کارمزد، مالیات، دریافتی خالص)
│   └── theme/                       # تم متریال ۳ (Color, Theme, Type)
├── MainActivity.kt                  # اکتیویتی اصلی نیتیو و نقطه‌ورود SetContent
└── apk/
    └── TorobPayCalc.apk             # فایل خروجی آپدیت‌شده APK
```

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

### 📊 جدول نمونه محاسبات معتبر:

| خالص هدف | کارمزد ($f$) | مالیات ($t$) | قیمت فروش نهایی | مبلغ کارمزد | مبلغ مالیات | کل کسورات |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| **۵٬۲۸۴٬۵۰۰ تومان** | ۱۷٪ | ۱۰٪ | **۶٬۵۰۰٬۰۰۰ تومان** | ۱٬۱۰۵٬۰۰۰ تومان | ۱۱۰٬۵۰۰ تومان | ۱٬۲۱۵٬۵۰۰ تومان |
| **۶٬۵۰۰٬۰۰۰ تومان** | ۱۷٪ | ۱۰٪ | **۷٬۹۹۵٬۰۸۰ تومان** | ۱٬۳۵۹٬۱۶۴ تومان | ۱۳۵٬۹۱۶ تومان | ۱٬۴۹۵٬۰۸۰ تومان |
| **۶٬۵۰۰٬۰۰۰ تومان** | ۰٪ | ۱۰٪ | **۶٬۵۰۰٬۰۰۰ تومان** | ۰ تومان | ۰ تومان | ۰ تومان |

---

## 🔧 نمونه کدهای اصلی پیاده‌سازی نیتیو

### ۱. موتور محاسبات مالی (`CalculationEngine.kt`)
```kotlin
fun calculate(targetNet: BigInteger, f: Int, t: Int): CalculationResult? {
    if (targetNet <= BigInteger.ZERO || !isValidRate(f, t)) return null

    val fBig = BigInteger.valueOf(f.toLong())
    val r = BigInteger.valueOf(f.toLong() * (10000L + t.toLong()))
    val k = D.subtract(r)

    val sale = targetNet.multiply(D).add(k).subtract(BigInteger.ONE).divide(k)
    val ded = sale.multiply(r).add(D.divide(BigInteger.valueOf(2L))).divide(D)
    val fee = sale.multiply(fBig).add(BigInteger.valueOf(5000L)).divide(BigInteger.valueOf(10000L))

    return CalculationResult(
        salesPrice = sale,
        feeAmount = fee,
        taxAmount = ded.subtract(fee),
        totalDeductions = ded,
        actualNet = sale.subtract(ded),
        rawSaleString = sale.toString()
    )
}
```

### ۲. مدیریت State در ViewModel (`MainViewModel.kt`)
```kotlin
class MainViewModel(private val repository: RatesRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun onAmountInputChanged(input: String) {
        val cleanDigits = CalculationEngine.toEnglishDigits(input).filter { it.isDigit() }
        if (cleanDigits.length > 15) return
        val formatted = if (cleanDigits.isNotEmpty()) {
            CalculationEngine.formatNumberWithCommas(BigInteger(cleanDigits))
        } else ""
        recalculate(formatted)
    }
}
```

---

## 🛠️ راهنمای بیلد و اجرای تست‌ها

پروژه را می‌توانید در **Android Studio** باز کرده یا از طریق ترمینال بیلد و تست کنید:

```bash
# پاکسازی و ساخت نسخه دیباگ APK
./gradlew clean :app:assembleDebug

# اجرای تمامی تست‌های واحد (Unit Tests)
./gradlew :app:testDebugUnitTest
```

---

## 📄 مجوز (License)

این پروژه تحت مجوز **MIT** منتشر شده است.

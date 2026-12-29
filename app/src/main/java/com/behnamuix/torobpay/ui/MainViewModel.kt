package com.behnamuix.torobpay.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.behnamuix.torobpay.data.RatesRepository
import com.behnamuix.torobpay.domain.CalculationEngine
import com.behnamuix.torobpay.domain.CalculationResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.math.BigInteger

data class MainUiState(
    val amountInput: String = "۶٬۵۰۰٬۰۰۰",
    val amountError: String? = null,
    val f: Int = RatesRepository.DEFAULT_COMMISSION_RATE,
    val t: Int = RatesRepository.DEFAULT_TAX_RATE,
    val calculationResult: CalculationResult? = null,
    val isSheetVisible: Boolean = false,
    val draftFInput: String = "۱۷",
    val draftTInput: String = "۱۰",
    val draftError: String? = null,
    val isDraftValid: Boolean = true,
    val toastMessage: String? = null
)

class MainViewModel(private val repository: RatesRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        val savedF = repository.getCommissionRate()
        val savedT = repository.getTaxRate()
        _uiState.update {
            it.copy(
                f = savedF,
                t = savedT,
                draftFInput = CalculationEngine.toPersianDigits(String.format(java.util.Locale.US, "%.2f", savedF / 100.0).removeSuffix(".00")),
                draftTInput = CalculationEngine.toPersianDigits(String.format(java.util.Locale.US, "%.2f", savedT / 100.0).removeSuffix(".00"))
            )
        }
        recalculate(_uiState.value.amountInput)
    }

    fun onAmountInputChanged(input: String) {
        val cleanDigits = CalculationEngine.toEnglishDigits(input).filter { it.isDigit() }
        if (cleanDigits.length > 15) return

        val formatted = if (cleanDigits.isNotEmpty()) {
            CalculationEngine.formatNumberWithCommas(BigInteger(cleanDigits))
        } else {
            ""
        }

        recalculate(formatted)
    }

    fun onClearAmount() {
        recalculate("")
    }

    private fun recalculate(formattedAmount: String) {
        val cleanDigits = CalculationEngine.toEnglishDigits(formattedAmount).filter { it.isDigit() }
        val isValid = cleanDigits.isNotEmpty() && cleanDigits.length <= 15 && BigInteger(cleanDigits) > BigInteger.ZERO

        val errorMsg = if (formattedAmount.isNotEmpty() && !isValid) {
            "مبلغ را با ۱ تا ۱۵ رقم و بزرگ‌تر از صفر وارد کنید."
        } else {
            null
        }

        val result = if (isValid) {
            CalculationEngine.calculate(
                targetNet = BigInteger(cleanDigits),
                f = _uiState.value.f,
                t = _uiState.value.t
            )
        } else {
            null
        }

        _uiState.update {
            it.copy(
                amountInput = formattedAmount,
                amountError = errorMsg,
                calculationResult = result
            )
        }
    }

    fun onOpenRatesSheet() {
        val currentF = _uiState.value.f
        val currentT = _uiState.value.t
        val fStr = CalculationEngine.toPersianDigits(String.format(java.util.Locale.US, "%.2f", currentF / 100.0).removeSuffix(".00"))
        val tStr = CalculationEngine.toPersianDigits(String.format(java.util.Locale.US, "%.2f", currentT / 100.0).removeSuffix(".00"))

        _uiState.update {
            it.copy(
                isSheetVisible = true,
                draftFInput = fStr,
                draftTInput = tStr,
                draftError = null,
                isDraftValid = true
            )
        }
    }

    fun onCloseRatesSheet() {
        _uiState.update { it.copy(isSheetVisible = false) }
    }

    fun onDraftFChanged(input: String) {
        _uiState.update { it.copy(draftFInput = input) }
        validateDraft()
    }

    fun onDraftTChanged(input: String) {
        _uiState.update { it.copy(draftTInput = input) }
        validateDraft()
    }

    private fun validateDraft() {
        val fVal = CalculationEngine.parseRate(_uiState.value.draftFInput)
        val tVal = CalculationEngine.parseRate(_uiState.value.draftTInput)
        val isValid = CalculationEngine.isValidRate(fVal, tVal)

        val warnMsg = if (isValid) null else "هر نرخ بین صفر و ۱۰۰ با حداکثر دو رقم اعشار و مجموع کسورات کمتر از ۱۰۰٪ باشد."

        _uiState.update {
            it.copy(
                isDraftValid = isValid,
                draftError = warnMsg
            )
        }
    }

    fun onSaveRates() {
        val fVal = CalculationEngine.parseRate(_uiState.value.draftFInput)
        val tVal = CalculationEngine.parseRate(_uiState.value.draftTInput)
        if (!CalculationEngine.isValidRate(fVal, tVal)) return

        repository.saveRates(fVal, tVal)
        _uiState.update {
            it.copy(
                f = fVal,
                t = tVal,
                isSheetVisible = false,
                toastMessage = "نرخ‌ها ذخیره شدند"
            )
        }
        recalculate(_uiState.value.amountInput)
    }

    fun onResetRatesToDefault() {
        val defaultF = RatesRepository.DEFAULT_COMMISSION_RATE
        val defaultT = RatesRepository.DEFAULT_TAX_RATE
        val fStr = CalculationEngine.toPersianDigits(String.format(java.util.Locale.US, "%.2f", defaultF / 100.0).removeSuffix(".00"))
        val tStr = CalculationEngine.toPersianDigits(String.format(java.util.Locale.US, "%.2f", defaultT / 100.0).removeSuffix(".00"))

        _uiState.update {
            it.copy(
                draftFInput = fStr,
                draftTInput = tStr,
                draftError = null,
                isDraftValid = true
            )
        }
    }

    fun onCopyClicked(context: Context) {
        val rawValue = _uiState.value.calculationResult?.rawSaleString ?: return
        if (!rawValue.matches(Regex("[0-9]{1,24}"))) return

        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("قیمت فروش", rawValue)
        clipboard.setPrimaryClip(clip)

        _uiState.update { it.copy(toastMessage = "قیمت فروش کپی شد") }
    }

    fun onToastDismissed() {
        _uiState.update { it.copy(toastMessage = null) }
    }

    class Factory(private val repository: RatesRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository) as T
        }
    }
}

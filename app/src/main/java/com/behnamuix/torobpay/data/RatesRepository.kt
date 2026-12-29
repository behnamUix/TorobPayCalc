package com.behnamuix.torobpay.data

import android.content.Context
import android.content.SharedPreferences

class RatesRepository(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getCommissionRate(): Int {
        return prefs.getInt(KEY_COMMISSION_RATE, DEFAULT_COMMISSION_RATE)
    }

    fun getTaxRate(): Int {
        return prefs.getInt(KEY_TAX_RATE, DEFAULT_TAX_RATE)
    }

    fun saveRates(commissionRate: Int, taxRate: Int) {
        prefs.edit()
            .putInt(KEY_COMMISSION_RATE, commissionRate)
            .putInt(KEY_TAX_RATE, taxRate)
            .apply()
    }

    fun resetRates() {
        prefs.edit()
            .putInt(KEY_COMMISSION_RATE, DEFAULT_COMMISSION_RATE)
            .putInt(KEY_TAX_RATE, DEFAULT_TAX_RATE)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "torobpay_rates_prefs"
        private const val KEY_COMMISSION_RATE = "commission_rate"
        private const val KEY_TAX_RATE = "tax_rate"

        const val DEFAULT_COMMISSION_RATE = 1700 // 17.00%
        const val DEFAULT_TAX_RATE = 1000 // 10.00%
    }
}

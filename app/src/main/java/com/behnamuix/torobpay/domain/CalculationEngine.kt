package com.behnamuix.torobpay.domain

import java.math.BigInteger
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

data class CalculationResult(
    val salesPrice: BigInteger,
    val feeAmount: BigInteger,
    val taxAmount: BigInteger,
    val totalDeductions: BigInteger,
    val actualNet: BigInteger,
    val rawSaleString: String
)

object CalculationEngine {
    private val D = BigInteger.valueOf(100_000_000L)

    fun toEnglishDigits(text: String): String {
        val builder = StringBuilder()
        for (ch in text) {
            when (ch) {
                in '۰'..'۹' -> builder.append((ch - '۰' + '0'.code).toChar())
                in '٠'..'٩' -> builder.append((ch - '٠' + '0'.code).toChar())
                '٫' -> builder.append('.')
                else -> builder.append(ch)
            }
        }
        return builder.toString()
    }

    fun toPersianDigits(text: String): String {
        val builder = StringBuilder()
        for (ch in text) {
            when (ch) {
                in '0'..'9' -> builder.append((ch - '0' + '۰'.code).toChar())
                '.' -> builder.append('٫')
                else -> builder.append(ch)
            }
        }
        return builder.toString()
    }

    fun formatNumberWithCommas(number: BigInteger): String {
        val symbols = DecimalFormatSymbols(Locale.US).apply {
            groupingSeparator = '٬'
        }
        val formatter = DecimalFormat("#,###", symbols)
        return toPersianDigits(formatter.format(number))
    }

    fun formatNumberWithCommas(text: String): String {
        val digits = toEnglishDigits(text).filter { it.isDigit() }
        if (digits.isEmpty()) return ""
        return try {
            val num = BigInteger(digits)
            formatNumberWithCommas(num)
        } catch (e: Exception) {
            ""
        }
    }

    fun parseRate(input: String): Int {
        val clean = toEnglishDigits(input.trim()).replace(',', '.')
        if (!clean.matches(Regex("""^\d{1,3}(\.\d{1,2})?$"""))) return -1
        return try {
            val num = clean.toDouble()
            Math.round(num * 100).toInt()
        } catch (e: Exception) {
            -1
        }
    }

    fun isValidRate(f: Int, t: Int): Boolean {
        if (f < 0 || t < 0 || t > 10000) return false
        val totalRate = f.toLong() * (10000L + t.toLong())
        return totalRate < 100_000_000L
    }

    fun calculateTotalDeductionRatePercentage(f: Int, t: Int): String {
        if (!isValidRate(f, t)) return "—"
        val totalRate = f.toDouble() * (10000.0 + t.toDouble()) / 1_000_000.0
        val formatted = String.format(Locale.US, "%.2f", totalRate).removeSuffix(".00")
        return toPersianDigits(formatted) + "٪"
    }

    fun formatRatePercentage(rateTimes100: Int): String {
        val rate = rateTimes100 / 100.0
        val formatted = String.format(Locale.US, "%.2f", rate).removeSuffix(".00")
        return toPersianDigits(formatted) + "٪"
    }

    fun calculate(targetNet: BigInteger, f: Int, t: Int): CalculationResult? {
        if (targetNet <= BigInteger.ZERO || !isValidRate(f, t)) return null

        val fBig = BigInteger.valueOf(f.toLong())
        val r = BigInteger.valueOf(f.toLong() * (10000L + t.toLong()))
        val k = D.subtract(r)

        if (k <= BigInteger.ZERO) return null

        // sale = (targetNet * D + k - 1) / k
        val numerator = targetNet.multiply(D).add(k).subtract(BigInteger.ONE)
        val sale = numerator.divide(k)

        // ded = (sale * r + D / 2) / D
        val halfD = D.divide(BigInteger.valueOf(2L))
        val ded = sale.multiply(r).add(halfD).divide(D)

        // fee = (sale * f + 5000) / 10000
        val fee = sale.multiply(fBig).add(BigInteger.valueOf(5000L)).divide(BigInteger.valueOf(10000L))

        val tax = ded.subtract(fee)
        val actualNet = sale.subtract(ded)

        return CalculationResult(
            salesPrice = sale,
            feeAmount = fee,
            taxAmount = tax,
            totalDeductions = ded,
            actualNet = actualNet,
            rawSaleString = sale.toString()
        )
    }
}

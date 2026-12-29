package com.behnamuix.torobpay

import com.behnamuix.torobpay.domain.CalculationEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import java.math.BigInteger

class CalculationUnitTest {

    @Test
    fun testSampleCalculation1() {
        // Target: 5,284,500, f = 17%, t = 10%
        // Expected: Sale = 6,500,000, Fee = 1,105,000, Tax = 110,500, Total = 1,215,500
        val target = BigInteger("5284500")
        val result = CalculationEngine.calculate(target, f = 1700, t = 1000)

        assertNotNull(result)
        result!!
        assertEquals(BigInteger("6500000"), result.salesPrice)
        assertEquals(BigInteger("1105000"), result.feeAmount)
        assertEquals(BigInteger("110500"), result.taxAmount)
        assertEquals(BigInteger("1215500"), result.totalDeductions)
        assertEquals(BigInteger("5284500"), result.actualNet)
        assertEquals("6500000", result.rawSaleString)
    }

    @Test
    fun testSampleCalculation2() {
        // Target: 6,500,000, f = 17%, t = 10%
        // Expected: Sale = 7,995,080, Fee = 1,359,164, Tax = 135,916, Total = 1,495,080
        val target = BigInteger("6500000")
        val result = CalculationEngine.calculate(target, f = 1700, t = 1000)

        assertNotNull(result)
        result!!
        assertEquals(BigInteger("7995080"), result.salesPrice)
        assertEquals(BigInteger("1359164"), result.feeAmount)
        assertEquals(BigInteger("135916"), result.taxAmount)
        assertEquals(BigInteger("1495080"), result.totalDeductions)
        assertEquals(BigInteger("6500000"), result.actualNet)
        assertEquals("7995080", result.rawSaleString)
    }

    @Test
    fun testSampleCalculationZeroFee() {
        // Target: 6,500,000, f = 0%, t = 10%
        // Expected: Sale = 6,500,000, Fee = 0, Tax = 0, Total = 0
        val target = BigInteger("6500000")
        val result = CalculationEngine.calculate(target, f = 0, t = 1000)

        assertNotNull(result)
        result!!
        assertEquals(BigInteger("6500000"), result.salesPrice)
        assertEquals(BigInteger("0"), result.feeAmount)
        assertEquals(BigInteger("0"), result.taxAmount)
        assertEquals(BigInteger("0"), result.totalDeductions)
        assertEquals(BigInteger("6500000"), result.actualNet)
    }

    @Test
    fun testDigitConversionAndFormatting() {
        assertEquals("1234567890", CalculationEngine.toEnglishDigits("۱۲۳۴۵۶۷۸۹۰"))
        assertEquals("۵٬۲۸۴٬۵۰۰", CalculationEngine.formatNumberWithCommas(BigInteger("5284500")))
    }

    @Test
    fun testInvalidRates() {
        // 99% + 10% => effective rate > 100% -> invalid
        val target = BigInteger("6500000")
        val result = CalculationEngine.calculate(target, f = 9900, t = 1000)
        assertNull(result)
    }
}

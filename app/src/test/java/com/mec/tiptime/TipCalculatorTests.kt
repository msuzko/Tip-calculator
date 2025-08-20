package com.mec.tiptime

import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.NumberFormat

class TipCalculatorTests {

    @Test
    fun calculate_20_percent_tip_noRoundup() {
        val actualTip = calculateTip(amount = 10.0, tipPercentage = 20.0, roundUp = false)
        val expectedTip = NumberFormat.getCurrencyInstance().format(2)
        assertEquals(expectedTip, actualTip)
    }
}
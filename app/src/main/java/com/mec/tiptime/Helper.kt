package com.mec.tiptime

import androidx.annotation.VisibleForTesting
import java.text.NumberFormat

@VisibleForTesting
internal fun calculateTip(amount: Double, tipPercentage: Double, roundUp: Boolean): String {
    var tip = amount * tipPercentage / 100
    if (roundUp) {
        tip = kotlin.math.ceil(tip)
    }
    return NumberFormat.getCurrencyInstance().format(tip)
}
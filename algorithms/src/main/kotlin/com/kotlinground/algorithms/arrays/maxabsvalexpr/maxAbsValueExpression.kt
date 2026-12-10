package com.kotlinground.algorithms.arrays.maxabsvalexpr

import kotlin.math.max
import kotlin.math.min

fun maxAbsValExpr(arr1: IntArray, arr2: IntArray): Int {
    // Direction coefficients for the 4 cases of removing absolute values
    // Each pair (dirs[k], dirs[k+1]) represents coefficients for arr1 and arr2
    val directionCoefficients = intArrayOf(1, -1, -1, 1, 1)

    // Track the maximum result across all cases
    var maxResult = -Int.MAX_VALUE
    val arrayLength = arr1.size

    // Iterate through 4 different sign combinations
    // These correspond to the 4 ways to remove absolute values from the expression
    for (caseIndex in 0..3) {
        // Get coefficients for current case
        val coefficientArr1 = directionCoefficients[caseIndex]
        val coefficientArr2 = directionCoefficients[caseIndex + 1]

        // Track maximum and minimum values for current case
        var maxValue: Int = -Int.MAX_VALUE
        var minValue: Int = Int.MAX_VALUE

        // Process each element in the arrays
        for (i in 0..<arrayLength) {
            // Calculate the expression value for current element and case
            // Formula: a * arr1[i] + b * arr2[i] + i
            val currentValue = coefficientArr1 * arr1[i] + coefficientArr2 * arr2[i] + i

            // Update maximum and minimum values seen so far
            maxValue = max(maxValue, currentValue)
            minValue = min(minValue, currentValue)

            // Update the overall maximum result
            // The difference (max - min) gives us the maximum absolute expression value
            maxResult = max(maxResult, maxValue - minValue)
        }
    }

    return maxResult
}

package com.kotlinground.algorithms.arrays.maxabsvalexpr

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource

class MaxAbsValExprTest {
    companion object {
        @JvmStatic
        fun testCases() = listOf(
            Arguments.of(intArrayOf(1, 2, 3, 4), intArrayOf(-1, 4, 5, 6), 13),
            Arguments.of(intArrayOf(1, -2, -5, 0, 10), intArrayOf(0, -2, -1, -7, -4), 20),
            Arguments.of(intArrayOf(1, 4, -2, 3), intArrayOf(2, -1, 3, -4), 13),
            Arguments.of(intArrayOf(1000000, -1000000), intArrayOf(-1000000, 1000000), 4000001),
            Arguments.of(intArrayOf(1000000, -1000000), intArrayOf(-1000000, 1000000), 4000001),
            Arguments.of(intArrayOf(7, 7, 7, 7, 7, 7), intArrayOf(0, 0, 0, 0, 0, 0), 5),
            Arguments.of(intArrayOf(7, 7, 7, 7, 7, 7), intArrayOf(0, 0, 0, 0, 0, 0), 5),
            Arguments.of(intArrayOf(0, 1, 2, 3, 4, 5, 6, 7, 8), intArrayOf(8, 7, 6, 5, 4, 3, 2, 1, 0), 24),
            Arguments.of(intArrayOf(1, 1, 1, 1, -1, -1, -1, -1), intArrayOf(1, -1, 1, -1, 1, -1, 1, -1), 11),
        )
    }

    @ParameterizedTest
    @MethodSource("testCases")
    fun `Maximum Absolute Value Expression`(arr1: IntArray, arr2: IntArray, expected: Int) {
        val actual = maxAbsValExpr(arr1, arr2)
        assertEquals(expected, actual)
    }
}

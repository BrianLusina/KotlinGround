package com.kotlinground.algorithms.hashmaps.sumoflargestprimessubstrings

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource

class SumOfLargestPrimesTest {
    companion object {
        @JvmStatic
        fun testCases() = listOf(
            Arguments.of("12234", 1469L),
            Arguments.of("111", 11L),
            Arguments.of("24680", 2L),
            Arguments.of("235711", 11639L),
            Arguments.of("9081726354", 287L),
            Arguments.of("1000000000", 0L),
            Arguments.of("3141592653", 1920971L),
            Arguments.of("6357501617", 6415753395L),
        )
    }

    @ParameterizedTest
    @MethodSource("testCases")
    fun `sum of largest primes of strings`(string: String, expected: Long) {
        val actual = sumOfLargestPrimes(string)
        assertEquals(expected, actual)
    }
}

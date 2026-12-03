package com.kotlinground.algorithms.hashmaps.sumoflargestprimessubstrings

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource

class SumOfLargestPrimesTest {
    companion object {
        @JvmStatic
        fun testCases() = listOf(
            Arguments.of("12234", 1469),
            Arguments.of("111", 11),
            Arguments.of("24680", 2),
            Arguments.of("235711", 11639),
            Arguments.of("9081726354", 287),
            Arguments.of("1000000000", 0),
            Arguments.of("3141592653", 1920971),
            Arguments.of("6357501617", 6415753395),
        )
    }

    @ParameterizedTest
    @MethodSource("testCases")
    fun `sum of largest primes of strings`(string: String, expected: Int) {
        val actual = sumOfLargestPrimes(string)
        assertEquals(expected, actual)
    }
}

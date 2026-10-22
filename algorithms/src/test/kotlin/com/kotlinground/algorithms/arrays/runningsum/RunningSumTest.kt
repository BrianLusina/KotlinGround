package com.kotlinground.algorithms.arrays.runningsum

import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertContentEquals

class RunningSumTest {
    companion object {
        @JvmStatic
        fun runningSumTestCases() = listOf(
            Arguments.of(intArrayOf(1, 2, 3, 4), intArrayOf(1, 3, 6, 10)),
            Arguments.of(intArrayOf(1, 1, 1, 1, 1), intArrayOf(1, 2, 3, 4, 5)),
            Arguments.of(intArrayOf(3, 1, 2, 10, 1), intArrayOf(3, 4, 6, 16, 17)),
        )
    }

    @ParameterizedTest
    @MethodSource("runningSumTestCases")
    fun `Running sum for 1D Array`(nums: IntArray, expected: IntArray) {
        val actual = runningSum(nums)
        assertContentEquals(expected, actual)
    }
}

package com.kotlinground.algorithms.trees.cyclelengthqueries

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource

class CycleLengthQueriesTest {
    companion object {
        @JvmStatic
        fun testCases() = listOf(
            Arguments.of(3, arrayOf(intArrayOf(5, 3), intArrayOf(4, 7), intArrayOf(2, 3)), intArrayOf(4, 5, 3)),
            Arguments.of(2, arrayOf(intArrayOf(1, 2)), intArrayOf(2)),
            Arguments.of(4, arrayOf(intArrayOf(4, 7), intArrayOf(8, 11)), intArrayOf(5, 5)),
            Arguments.of(2, arrayOf(intArrayOf(2, 3)), intArrayOf(3)),
            Arguments.of(5, arrayOf(intArrayOf(1, 16), intArrayOf(2, 17)), intArrayOf(5, 4)),
            Arguments.of(10,arrayOf(intArrayOf(512, 1023), intArrayOf(512, 513)), intArrayOf(19, 3)),
            Arguments.of(25,arrayOf(intArrayOf(1, 16777216), intArrayOf(16777216, 33554431), intArrayOf(16777216, 16777217)), intArrayOf(25, 49, 3)),
        )
    }

    @ParameterizedTest
    @MethodSource("testCases")
    fun `cycle length queries of tree test`(n: Int, queries: Array<IntArray>, expected: IntArray) {
        val actual = cycleLengthQueries(n, queries)
        assertArrayEquals(expected, actual)
    }
}

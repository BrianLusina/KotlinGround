package com.kotlinground.puzzles.arrays.productofarrayexceptself

import org.junit.jupiter.api.Test
import kotlin.test.assertContentEquals

class ProductOfArrayExceptSelfTest {
    @Test
    fun `should return (24, 12, 8, 6) for nums = (1, 2, 3, 4)`() {
        val nums = intArrayOf(1, 2, 3, 4)
        val expected = intArrayOf(24, 12, 8, 6)
        val actual = productExceptSelf(nums)
        assertContentEquals(expected, actual)
    }

    @Test
    fun `should return (0, 0, 9, 0, 0) for nums = (-1, 1, 0, -3, 3)`() {
        val nums = intArrayOf(-1, 1, 0, -3, 3)
        val expected = intArrayOf(0, 0, 9, 0, 0)
        val actual = productExceptSelf(nums)
        assertContentEquals(expected, actual)
    }
}

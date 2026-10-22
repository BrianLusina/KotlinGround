package com.kotlinground.algorithms.arrays.runningsum

fun runningSum(nums: IntArray): IntArray {
    val n = nums.size
    for (idx in 1 until n) {
        nums[idx] = nums[idx] + nums[idx-1]
    }

    return nums
}

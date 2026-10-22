package com.javaground.algorithms.arrays.runningsum;

public class RunningSum {
    /**
     * Calculates the running sum of an array.
     * The running sum at index i is the sum of all elements from index 0 to i.
     *
     * @param nums The input array of integers
     * @return The same array modified to contain running sums
     */
    public static int[] runningSum(int[] nums) {
        // Start from index 1 since the first element remains unchanged
        // Each element becomes the sum of itself and all previous elements
        for (int i = 1; i < nums.length; i++) {
            // Add the previous cumulative sum to the current element
            nums[i] = nums[i] + nums[i - 1];
        }

        // Return the modified array containing running sums
        return nums;
    }
}

package com.javaground.algorithms.arrays.maxabsvalexpr;

public class MaxAbsValueExpression {
    public static int of(int[] arr1, int[] arr2) {
        // Direction coefficients for the 4 cases of removing absolute values
        // Each pair (dirs[k], dirs[k+1]) represents coefficients for arr1 and arr2
        int[] directions = {1, -1, -1, 1, 1};

        // Initialize constants
        final int INFINITY = 1 << 30;  // Large value for initialization (2^30)
        int maxResult = -INFINITY;     // Track the maximum result across all cases
        int arrayLength = arr1.length;

        // Iterate through 4 different sign combinations
        // These correspond to the 4 ways to remove absolute values from the expression
        for (int caseIndex = 0; caseIndex < 4; ++caseIndex) {
            // Get coefficients for current case
            int coefficientArr1 = directions[caseIndex];
            int coefficientArr2 = directions[caseIndex + 1];

            // Track maximum and minimum values for current case
            int maxValue = -INFINITY;
            int minValue = INFINITY;

            // Process each element in the arrays
            for (int i = 0; i < arrayLength; ++i) {
                // Calculate the expression value for current element and case
                // Formula: a * arr1[i] + b * arr2[i] + i
                int currentValue = coefficientArr1 * arr1[i] + coefficientArr2 * arr2[i] + i;

                // Update maximum and minimum values seen so far
                maxValue = Math.max(maxValue, currentValue);
                minValue = Math.min(minValue, currentValue);

                // Update the overall maximum result
                // The difference (max - min) gives us the maximum absolute expression value
                maxResult = Math.max(maxResult, maxValue - minValue);
            }
        }

        return maxResult;
    }
}

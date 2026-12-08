package com.javaground.algorithms.trees.cyclelengthqueries;

public class CycleLengthQueries {
    /**
     * Calculates the cycle length for each query in a complete binary tree.
     * For each query, finds the length of the cycle formed by the path from node a to node b
     * and the edge connecting them.
     *
     * @param n The height of the complete binary tree (tree has 2^n - 1 nodes)
     * @param queries Array of queries where each query contains two node values [a, b]
     * @return Array containing the cycle length for each query
     */
    public static int[] of(int n, int[][] queries) {
        int numberOfQueries = queries.length;
        int[] result = new int[numberOfQueries];

        // Process each query
        for (int queryIndex = 0; queryIndex < numberOfQueries; queryIndex++) {
            int nodeA = queries[queryIndex][0];
            int nodeB = queries[queryIndex][1];

            // Initialize cycle length (starts at 1 for the direct edge between a and b)
            int cycleLength = 1;

            // Find the lowest common ancestor (LCA) by moving up the tree
            // In a complete binary tree, parent of node x is x/2 (or x >> 1)
            while (nodeA != nodeB) {
                if (nodeA > nodeB) {
                    // Move nodeA up to its parent
                    nodeA >>= 1;  // Equivalent to nodeA = nodeA / 2
                } else {
                    // Move nodeB up to its parent
                    nodeB >>= 1;  // Equivalent to nodeB = nodeB / 2
                }
                // Increment cycle length for each step taken
                cycleLength++;
            }

            // Store the cycle length for this query
            result[queryIndex] = cycleLength;
        }

        return result;
    }
}

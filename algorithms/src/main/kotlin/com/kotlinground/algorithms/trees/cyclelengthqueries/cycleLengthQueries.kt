package com.kotlinground.algorithms.trees.cyclelengthqueries

@Suppress("UnusedParameter") // n is part of the problem signature, the tree depth is implied by the queries
fun cycleLengthQueries(n: Int, queries: Array<IntArray>): IntArray {
    val numberOfQueries: Int = queries.size
    val result = IntArray(numberOfQueries)

    // Process each query
    for (queryIndex in 0..<numberOfQueries) {
        var nodeA = queries[queryIndex][0]
        var nodeB = queries[queryIndex][1]

        // Initialize cycle length (starts at 1 for the direct edge between a and b)
        var cycleLength = 1

        // Find the lowest common ancestor (LCA) by moving up the tree
        // In a complete binary tree, parent of node x is x/2 (or x >> 1)
        while (nodeA != nodeB) {
            if (nodeA > nodeB) {
                // Move nodeA up to its parent
                nodeA = nodeA shr 1 // Equivalent to nodeA = nodeA / 2
            } else {
                // Move nodeB up to its parent
                nodeB = nodeB shr 1 // Equivalent to nodeB = nodeB / 2
            }
            // Increment cycle length for each step taken
            cycleLength++
        }

        // Store the cycle length for this query
        result[queryIndex] = cycleLength
    }

    return result
}

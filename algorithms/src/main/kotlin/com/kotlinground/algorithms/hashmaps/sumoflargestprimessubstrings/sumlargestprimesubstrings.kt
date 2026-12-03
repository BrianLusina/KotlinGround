package com.kotlinground.algorithms.hashmaps.sumoflargestprimessubstrings

import com.kotlinground.ktmath.primes.isPrime

fun sumOfLargestPrimes(s: String): Long {
    val primeSet = hashSetOf<Long>()
    val stringLength = s.length

    // Iterate through all possible substrings
    for (startIndex in s.indices) {
        var currentNumber = 0L
        // build numbers from substrings starting at startIndex
        for (endIndex in startIndex until stringLength) {
            // Append the next digit to form a new number
            currentNumber = currentNumber * 10 + (s[endIndex] - '0')

            // Check if the formed number is a prime and add it to the set
            if (isPrime(currentNumber)) {
                primeSet.add(currentNumber)
            }
        }
    }

    val sortedPrimes = primeSet.sorted().reversed()
    // take the top 3 primes and sum them
    return sortedPrimes.take(3).sum()
}


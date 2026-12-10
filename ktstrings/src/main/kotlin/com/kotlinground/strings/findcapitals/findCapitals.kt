package com.kotlinground.strings.findcapitals

fun findCapitals(word: String): IntArray {
    return word.indices
        .filter { word[it].isUpperCase() }
        .toIntArray()
}

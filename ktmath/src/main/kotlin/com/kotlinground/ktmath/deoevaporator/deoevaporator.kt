package com.kotlinground.ktmath.deoevaporator

import kotlin.math.ceil
import kotlin.math.ln

const val PERCENTAGE = 100
const val ONE = 1

@Suppress("UnusedParameter") // content is part of the problem signature, the result only depends on the rates
fun evaporator(content: Double, evapPerDay: Double, threshold: Double): Int =
    ceil(ln(threshold / PERCENTAGE) / ln(ONE - (evapPerDay / PERCENTAGE))).toInt()

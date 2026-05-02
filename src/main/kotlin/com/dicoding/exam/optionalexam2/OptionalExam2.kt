package com.dicoding.exam.optionalexam2

// TODO
fun minAndMax(number: Int): Int {
    val digits = number.toString().map { num -> num.digitToInt() }

    val maxDigit = digits.maxOrNull()
    val minDigit = digits.minOrNull()

    val result = (if (maxDigit !== null) maxDigit else 0) + (if (minDigit !== null) minDigit else 0)

    return result
}

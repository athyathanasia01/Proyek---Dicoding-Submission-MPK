package com.dicoding.exam.optionalexam3

// TODO
fun manipulateString(str: String, int: Int): String {
    val numberRegex = "\\d+".toRegex()
    val foundNumber = numberRegex.find(str)

    return if (foundNumber !== null) {
        val strNumber = foundNumber.value.toInt()
        val multiplier = strNumber * int
        str.replace(foundNumber.value, "") + multiplier
    } else {
        str + int
    }
}

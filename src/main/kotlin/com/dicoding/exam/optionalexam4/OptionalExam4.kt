package com.dicoding.exam.optionalexam4

// TODO
fun getMiddleCharacters(string: String): String {
    val charLength = string.length;
    val middle = charLength / 2

    return if (charLength % 2 == 0) {
        string.substring(middle-1, middle+1)
    } else {
        string[middle].toString()
    }
}
package com.dicoding.exam.optionalexam3

// TODO
fun manipulateString(str: String, int: Int): String {
    val regex = Regex("\\d+")
    val match = regex.find(str)

    return if (match != null) {
        val numberPart = match.value.toInt()
        val textPart = str.substringBefore(match.value)
        val multiplied = numberPart * int
        "$textPart$multiplied"
    } else {
        "$str$int"
    }
}

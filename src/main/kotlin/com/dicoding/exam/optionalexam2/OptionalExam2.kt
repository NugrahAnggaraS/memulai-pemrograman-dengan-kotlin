package com.dicoding.exam.optionalexam2

// TODO
fun minAndMax(number: Int): Int {
    val numString = number.toString().toCharArray()
    val sorted = numString.map { it.digitToInt() }.sorted()
    return sorted.max() + sorted.min()
}

package com.dicoding.exam.optionalexam1

// TODO
fun sumOfBigThree(vararg numbers: Int): Int {
    return numbers.sorted().subList(numbers.size - 3, numbers.size).sum()
}

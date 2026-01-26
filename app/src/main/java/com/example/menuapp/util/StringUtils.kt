package com.example.menuapp.util

fun limitToWords(text: String, maxWords: Int = 3): String {
    return text
        .trim()
        .split(Regex("\\s+"))   // handles extra spaces safely
        .take(maxWords)
        .joinToString(" ")
}
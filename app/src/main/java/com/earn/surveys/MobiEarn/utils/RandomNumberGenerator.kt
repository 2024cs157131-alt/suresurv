package com.earn.surveys.MobiEarn.utils

class RandomNumberGenerator() {
    private val alphaNumeric = ('A'..'Z') + ('a'..'z') + ('0'..'9')
    fun generateAlphanumericString() : String {
        return buildString {
            repeat(10) { append(alphaNumeric.random()) }
        }
    }
}
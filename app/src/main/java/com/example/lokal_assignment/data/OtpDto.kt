package com.example.lokal_assignment.data

data class OtpDto(
    val otp: String,
    val generatedAt: Long,
    var attemptsLeft: Int
)
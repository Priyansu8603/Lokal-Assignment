package com.example.lokal_assignment.data

sealed class OtpResult {

    object Success : OtpResult()

    object Expired : OtpResult()

    object AttemptsExceeded : OtpResult()

    object OtpNotFound : OtpResult()

    data class Invalid(
        val attemptsLeft: Int
    ) : OtpResult()
}

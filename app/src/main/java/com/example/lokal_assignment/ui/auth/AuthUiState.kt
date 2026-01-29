package com.example.lokal_assignment.ui.auth

sealed class AuthUiState {

    data class EmailInput(
        val email: String = "",
        val errorMessage: String? = null
    ) : AuthUiState()

    data class OtpInput(
        val email: String,
        val otp:String="",
        val errorMessage: String? = null,
        val attemptsLeft: Int = 3,
        val generatedAt: Long
    ) : AuthUiState()

    data class LoggedIn(
        val sessionStartedAt: Long
    ) : AuthUiState()
}

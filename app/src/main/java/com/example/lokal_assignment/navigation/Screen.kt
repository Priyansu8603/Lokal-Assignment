package com.example.lokal_assignment.navigation

sealed class Screen(val route : String) {
    object EmailScreen : Screen("email")
    object OtpScreen : Screen("otp/{email}") {
        fun createRoute(email: String) = "otp/$email"
    }
    object SessionScreen : Screen("session")
}
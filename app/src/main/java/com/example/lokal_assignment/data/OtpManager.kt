package com.example.lokal_assignment.data

import kotlin.random.Random

private const val OTP_EXPIRY_MILLIS = 60_000L
private const val MAX_ATTEMPTS = 3

class OtpManager {

    private val otpDataStore = mutableMapOf<String, OtpDto>()

    fun generateOtp(email: String): String {
        val otp = generateSixDigitOtp()
        otpDataStore[email] = OtpDto(
            otp = otp,
            generatedAt = System.currentTimeMillis(),
            attemptsLeft = MAX_ATTEMPTS
        )
        return otp
    }


    fun validateOtp(email: String, inputOtp: String): OtpResult {
        val otpData = otpDataStore[email]
            ?: return OtpResult.OtpNotFound

        val isExpired =
            System.currentTimeMillis() - otpData.generatedAt > OTP_EXPIRY_MILLIS

        if (isExpired) {
            otpDataStore.remove(email)
            return OtpResult.Expired
        }

        if (otpData.attemptsLeft <= 0) {
            otpDataStore.remove(email)
            return OtpResult.AttemptsExceeded
        }

        if (otpData.otp != inputOtp) {
            otpData.attemptsLeft--
            return OtpResult.Invalid(
                attemptsLeft = otpData.attemptsLeft
            )
        }

        otpDataStore.remove(email)
        return OtpResult.Success
    }

    fun getOtp(email: String): OtpDto? {
        return otpDataStore[email]
    }


    private fun generateSixDigitOtp(): String {
        return Random.nextInt(100000, 1_000000).toString()
    }
}

package com.example.lokal_assignment.viewmodel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.lokal_assignment.data.OtpManager
import com.example.lokal_assignment.data.OtpResult
import com.example.lokal_assignment.ui.auth.AuthUiState
import timber.log.Timber

class AuthViewModel : ViewModel() {

    private val otpManager = OtpManager()

    var uiState by mutableStateOf<AuthUiState>(AuthUiState.EmailInput())
        private set

    fun onEmailChanged(email: String) {
        uiState = AuthUiState.EmailInput(email = email)
    }

    fun onSendOtpClicked() {
        val state = uiState as? AuthUiState.EmailInput ?: return

        if (!isValidEmail(state.email)) {
            uiState = state.copy(
                errorMessage = "Please enter a valid email address"
            )
            return
        }

        otpManager.generateOtp(state.email)
        val otpData = otpManager.getOtp(state.email)!!
        Timber.d("OTP generated for ${state.email}")

        uiState = AuthUiState.OtpInput(
            email = state.email,
            generatedAt = otpData.generatedAt,
            attemptsLeft = otpData.attemptsLeft
        )
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun onOtpChanged(value: String) {
        val state = uiState as? AuthUiState.OtpInput ?: return
        uiState = state.copy(otp = value,errorMessage = null)
    }

    fun onVerifyOtpClicked() {
        val state = uiState as? AuthUiState.OtpInput ?: return

        if (state.otp.length < 6) {
            uiState = state.copy(
                errorMessage = "Please enter 6-digit OTP"
            )
            return
        }

        when (val result = otpManager.validateOtp(state.email, state.otp)) {

            OtpResult.Success -> {
                Timber.d("OTP validation success")
                uiState = AuthUiState.LoggedIn(
                    sessionStartedAt = System.currentTimeMillis()
                )
            }

            is OtpResult.Invalid -> {
                Timber.w("OTP invalid")
                uiState = state.copy(
                    errorMessage = "Incorrect OTP",
                    attemptsLeft = result.attemptsLeft
                )
            }

            OtpResult.Expired -> {
                Timber.w("OTP expired")
                uiState = state.copy(
                    errorMessage = "OTP expired. Please resend."
                )
            }

            OtpResult.AttemptsExceeded -> {
                Timber.w("Attempts Exceeded")
                uiState = state.copy(
                    errorMessage = "Attempts exceeded. Please resend OTP.",
                    attemptsLeft = 0
                )
            }

            OtpResult.OtpNotFound -> {
                uiState = state.copy(
                    errorMessage = "OTP Not found.",
                    attemptsLeft = 0
                )
            }
        }
    }

    fun resendOtp() {
        val state = uiState as? AuthUiState.OtpInput ?: return
        otpManager.generateOtp(state.email)
        val otpData = otpManager.getOtp(state.email)!!

        Timber.d("OTP resent")

        uiState = state.copy(
            otp = "",
            errorMessage = null,
            attemptsLeft = otpData.attemptsLeft,
            generatedAt = otpData.generatedAt
        )
    }

    fun logout() {
        Timber.d("User logged out")
        uiState = AuthUiState.EmailInput()
    }

    fun onOtpBackPressed() {
        val state = uiState as? AuthUiState.OtpInput ?: return
        uiState = AuthUiState.EmailInput(email = state.email)
    }
}
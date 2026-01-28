package com.example.lokal_assignment.ui.auth

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.lokal_assignment.R
import kotlinx.coroutines.delay

private const val OTP_LENGTH = 6
private const val RESEND_TIMEOUT_SECONDS = 60

@Composable
fun OtpScreen(
    modifier: Modifier = Modifier,
    email: String,
    onOtpVerified: () -> Unit,
    onResendOtp: () -> Unit = {}
) {

    var otpField by rememberSaveable(
        stateSaver = TextFieldValue.Saver
    ) {
        mutableStateOf(TextFieldValue(""))
    }

    var remainingSeconds by rememberSaveable { mutableStateOf(RESEND_TIMEOUT_SECONDS) }

    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    // ⏳ Countdown (rotation safe)
    LaunchedEffect(remainingSeconds) {
        if (remainingSeconds > 0) {
            delay(1_000)
            remainingSeconds--
        }
    }

    val otpText = otpField.text
    val focusedIndex =
        if (otpText.length < OTP_LENGTH) otpText.length else OTP_LENGTH - 1

    Surface(
        modifier = modifier
            .fillMaxSize()
            .imePadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Verify OTP",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Enter the 6-digit code sent to ${maskEmail(email)}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        focusRequester.requestFocus()
                        keyboardController?.show()
                    },
                contentAlignment = Alignment.Center
            ) {

                HiddenOtpTextField(
                    value = otpField,
                    onValueChange = { newValue ->
                        val filtered = newValue.text.filter { it.isDigit() }
                            .take(OTP_LENGTH)

                        otpField = TextFieldValue(
                            text = filtered,
                            selection = TextRange(filtered.length) // 🔥 FORCE cursor at end
                        )
                    },
                    focusRequester = focusRequester
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(OTP_LENGTH) { index ->
                        OtpDigitBox(
                            digit = otpText.getOrNull(index)?.toString().orEmpty(),
                            isFocused = index == focusedIndex
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onOtpVerified,
                enabled = otpText.length == OTP_LENGTH,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Verify")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (remainingSeconds > 0) {
                Text(
                    text = "Resend OTP in ${formatTime(remainingSeconds)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                TextButton(
                    onClick = {
                        otpField = TextFieldValue("")
                        remainingSeconds = RESEND_TIMEOUT_SECONDS
                        onResendOtp()
                        focusRequester.requestFocus()
                        keyboardController?.show()
                    }
                ) {
                    Text("Resend OTP")
                }
            }
        }
    }
}

@Composable
private fun HiddenOtpTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    focusRequester: FocusRequester
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier
            .size(1.dp)
            .focusRequester(focusRequester),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.NumberPassword
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}

@Composable
private fun OtpDigitBox(
    digit: String,
    isFocused: Boolean
) {
    val primary = MaterialTheme.colorScheme.primary

    val elevation by animateFloatAsState(
        targetValue = if (isFocused) 14f else 0f,
        label = "elevation"
    )

    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.05f else 1f,
        label = "scale"
    )

    val borderColor by animateColorAsState(
        targetValue = if (isFocused) primary
        else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
        label = "borderColor"
    )

    Box(
        modifier = Modifier
            .size(48.dp)
            .scale(scale)
            .graphicsLayer {
                shadowElevation = elevation
                shape = RoundedCornerShape(12.dp)
                clip = false
                ambientShadowColor = primary
                spotShadowColor = primary
            }
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 2.dp,
                color = borderColor,
                shape = RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = digit,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

/* ---------- Helpers ---------- */

private fun formatTime(seconds: Int): String {
    val minutes = seconds / 60
    val remaining = seconds % 60
    return "%02d:%02d".format(minutes, remaining)
}

private fun maskEmail(email: String): String {
    val parts = email.split("@")
    if (parts.size != 2) return email

    val name = parts[0]
    val domain = parts[1]

    val visibleChars = 4.coerceAtMost(name.length)
    val masked = "*".repeat(name.length - visibleChars)

    return masked + name.takeLast(visibleChars) + "@$domain"
}

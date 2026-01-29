    package com.example.lokal_assignment.ui.auth

    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Spacer
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.height
    import androidx.compose.foundation.layout.imePadding
    import androidx.compose.foundation.layout.padding
    import androidx.compose.material3.Button
    import androidx.compose.material3.Card
    import androidx.compose.material3.CardDefaults
    import androidx.compose.material3.MaterialTheme
    import androidx.compose.material3.OutlinedTextField
    import androidx.compose.material3.Text
    import androidx.compose.runtime.Composable
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.text.TextStyle
    import androidx.compose.ui.text.font.Font
    import androidx.compose.ui.text.font.FontFamily
    import androidx.compose.ui.unit.dp
    import com.example.lokal_assignment.R
    import com.example.lokal_assignment.viewmodel.AuthViewModel

    @Composable
    fun EmailScreen(
        authViewModel : AuthViewModel,
        modifier: Modifier = Modifier,
    ) {
        val uiState = authViewModel.uiState

        val state = when (uiState) {
            is AuthUiState.EmailInput -> uiState
            else -> return
        }

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .imePadding(),
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Enter your Email Address",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 12.dp),
                fontFamily = FontFamily(Font(R.font.poppins_bold)),

                )

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    OutlinedTextField(
                        value = state.email,
                        onValueChange = { newEmail ->
                            authViewModel.onEmailChanged(newEmail)
                        },
                        label = { Text("Email address",fontFamily = FontFamily(Font(R.font.poppins_bold)),) },
                        isError = state.errorMessage != null,
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        textStyle = TextStyle( fontFamily = FontFamily(Font(R.font.poppins_bold))),
                        )

                    if (state.errorMessage != null) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = state.errorMessage,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = { authViewModel.onSendOtpClicked()},
                        enabled = state.email.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()

                    ) {
                        Text("Send OTP",fontFamily = FontFamily(Font(R.font.poppins_bold)),)
                    }
                }
            }
        }
    }

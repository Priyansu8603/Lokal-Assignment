package com.example.lokal_assignment.ui.session

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.example.lokal_assignment.R
import com.example.lokal_assignment.ui.auth.AuthUiState
import com.example.lokal_assignment.viewmodel.AuthViewModel
import kotlinx.coroutines.delay
@Composable
fun SessionScreen(
    authViewModel : AuthViewModel,
    modifier: Modifier = Modifier,
) {
    val uiState = authViewModel.uiState

    val state = when (uiState) {
        is AuthUiState.LoggedIn -> uiState
        else -> return
    }

    val now by produceState(initialValue = System.currentTimeMillis()) {
        while (true) {
            value = System.currentTimeMillis()
            delay(1_000)
        }
    }

    val elapsedMillis by remember(state.sessionStartedAt, now) {
        derivedStateOf {
            now - state.sessionStartedAt
        }
    }

    val totalSeconds = elapsedMillis / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    val durationText = "%02d:%02d".format(minutes, seconds)

    val startTimeText = remember(state.sessionStartedAt) {
        java.text.SimpleDateFormat(
            "hh:mm:ss a",
            java.util.Locale.getDefault()
        ).format(java.util.Date(state.sessionStartedAt))
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFFEB3B))
            .padding(16.dp)
    ) {

        Card(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .width(200.dp),
            shape = RoundedCornerShape(18.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(vertical = 16.dp, horizontal = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Session Started",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = startTimeText,
                    style = MaterialTheme.typography.titleMedium,
                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                )

                Spacer(modifier = Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .height(1.dp)
                        .fillMaxWidth()
                        .background(
                            Color.DarkGray
                        )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Elapsed Time",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                    ,fontFamily = FontFamily(Font(R.font.poppins_medium))
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = durationText,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                )
            }
        }

        Text(
            text = "Session Screen",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.align(Alignment.Center)
            ,fontFamily = FontFamily(Font(R.font.poppins_semibold)),
        )

        Button(
            onClick = {authViewModel.logout()},
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(all=10.dp)
        ) {
            Text("Logout",fontFamily = FontFamily(Font(R.font.poppins_medium)))
        }
    }
}

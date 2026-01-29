package com.example.lokal_assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.lokal_assignment.navigation.AppNavigation
import com.example.lokal_assignment.ui.theme.LokalAssignmentTheme
import com.example.lokal_assignment.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            LokalAssignmentTheme {

                val navController = rememberNavController()
                val authViewModel: AuthViewModel = viewModel()

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { paddingValues ->

                    AppNavigation(
                        navController = navController,
                        paddingValues = paddingValues,
                        authViewModel = authViewModel
                    )
                }
            }
        }
    }
}
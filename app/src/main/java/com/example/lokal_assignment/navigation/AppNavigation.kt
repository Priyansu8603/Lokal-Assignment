package com.example.lokal_assignment.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.lokal_assignment.ui.auth.AuthUiState
import com.example.lokal_assignment.ui.auth.EmailScreen
import com.example.lokal_assignment.ui.auth.OtpScreen
import com.example.lokal_assignment.ui.session.SessionScreen
import com.example.lokal_assignment.viewmodel.AuthViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    paddingValues: PaddingValues,
    authViewModel: AuthViewModel
) {
    val currentRoute = navController.currentBackStackEntryFlow
        .collectAsState(initial = navController.currentBackStackEntry)
        .value
        ?.destination
        ?.route

    LaunchedEffect(authViewModel.uiState) {
        when (authViewModel.uiState) {
            is AuthUiState.EmailInput -> {
                if (currentRoute != Screen.EmailScreen.route) {
                    navController.navigate(Screen.EmailScreen.route) {
                        popUpTo(0)
                    }
                }
            }

            is AuthUiState.OtpInput -> {
                if (currentRoute != Screen.OtpScreen.route){
                    navController.navigate(Screen.OtpScreen.route)
                }
            }

            is AuthUiState.LoggedIn -> {
                if (currentRoute != Screen.SessionScreen.route){
                    navController.navigate(Screen.SessionScreen.route) {
                        popUpTo(Screen.EmailScreen.route) {
                            inclusive = true
                        }
                    }
                }
            }
        }
    }


    NavHost(
        navController = navController,
        startDestination = Screen.EmailScreen.route,
        modifier = Modifier.padding(paddingValues)
    ) {

        composable(route = Screen.EmailScreen.route) {
            EmailScreen(
                authViewModel = authViewModel,
                modifier = Modifier.padding(paddingValues),
            )
        }

        composable(Screen.OtpScreen.route) {
            OtpScreen(
                authViewModel = authViewModel,
            )
        }

        composable(route = Screen.SessionScreen.route) {
            SessionScreen(
                authViewModel = authViewModel
            )
        }
    }
}
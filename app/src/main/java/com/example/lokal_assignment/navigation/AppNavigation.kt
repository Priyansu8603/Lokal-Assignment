package com.example.lokal_assignment.navigation

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.lokal_assignment.ui.auth.EmailScreen
import com.example.lokal_assignment.ui.auth.OtpScreen
import com.example.lokal_assignment.ui.session.SessionScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    paddingValues: PaddingValues
) {


    NavHost(
        navController = navController,
        startDestination = Screen.EmailScreen.route,
        modifier = Modifier.padding(paddingValues)
    ) {

        composable(route = Screen.EmailScreen.route) {
            EmailScreen(
                modifier = Modifier.padding(paddingValues),
                onOtpSent = { email ->
                    navController.navigate(
                        Screen.OtpScreen.createRoute(email)
                    )
                }
            )
        }

        composable(
            route = Screen.OtpScreen.route,
            arguments = listOf(
                navArgument("email") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: return@composable

            OtpScreen(
                modifier = Modifier.padding(paddingValues),
                email = email,
                onOtpVerified = {
                    navController.navigate(Screen.SessionScreen.route) {
                        popUpTo(Screen.EmailScreen.route) {
                            inclusive = true
                        }
                    }
                }
            ){

            }
        }

        composable(route = Screen.SessionScreen.route) {
            SessionScreen(
                onLogout = {
                    navController.navigate(Screen.EmailScreen.route) {
                        popUpTo(0)
                    }
                }
            )
        }
    }
}
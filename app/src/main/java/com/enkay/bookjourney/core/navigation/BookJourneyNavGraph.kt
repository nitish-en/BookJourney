package com.enkay.bookjourney.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.enkay.bookjourney.feature.authentication.ui.screen.LoginScreen
import com.enkay.bookjourney.feature.authentication.ui.screen.RegisterScreen
import com.enkay.bookjourney.feature.dashboard.ui.DashboardScreen
import com.enkay.bookjourney.feature.splash.ui.SplashScreen

@Composable
fun BookJourneyNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {

        composable(Routes.SPLASH) {
            SplashScreen(
                onLoadingFinished = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.SPLASH) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.LOGIN) {

            LoginScreen(

                onRegisterClick = {

                    navController.navigate(Routes.REGISTER)

                }

            )

        }

        composable(Routes.REGISTER) {

            RegisterScreen(

                onRegistrationSuccess = {

                    navController.navigate(Routes.LOGIN) {

                        popUpTo(Routes.REGISTER) {
                            inclusive = true
                        }

                    }

                },

                onBackToLogin = {

                    navController.popBackStack()

                }

            )

        }

        composable(Routes.DASHBOARD) {
            DashboardScreen()
        }
    }
}
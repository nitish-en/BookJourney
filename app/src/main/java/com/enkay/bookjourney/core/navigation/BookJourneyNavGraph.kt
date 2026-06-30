package com.enkay.bookjourney.core.navigation

import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.enkay.bookjourney.feature.authentication.ui.screen.LoginScreen
import com.enkay.bookjourney.feature.authentication.ui.screen.RegisterScreen
import com.enkay.bookjourney.feature.dashboard.ui.screen.DashboardScreen
import com.enkay.bookjourney.feature.library.ui.screen.*
import com.enkay.bookjourney.feature.library.ui.viewmodel.BookDetailsViewModel
import com.enkay.bookjourney.feature.settings.ui.screen.SettingsScreen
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
                onNavigateToLogin = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToDashboard = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onRegisterClick = {
                    navController.navigate(Routes.REGISTER)
                }
            )
        }

        composable(Routes.REGISTER) {
            RegisterScreen(
                onRegistrationSuccess = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.REGISTER) { inclusive = true }
                    }
                },
                onBackToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(
                onLibraryClick = {
                    navController.navigate(Routes.LIBRARY)
                },
                onContinueReadingClick = {},
                onJournalClick = {},
                onStatisticsClick = {},
                onSettingsClick = {
                    navController.navigate(Routes.SETTINGS)
                }
            )
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.LIBRARY) {
            LibraryScreen(
                onNavigateToAddBook = {
                    navController.navigate(Routes.ADD_BOOK)
                },
                onNavigateToBook = { bookId ->
                    navController.navigate(Routes.bookDetails(bookId))
                }
            )
        }

        composable(Routes.ADD_BOOK) {
            AddBookScreen(
                onBookSaved = {
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // ✅ FIXED BOOK DETAILS (CLEAN ARCHITECTURE)
        composable(
            route = Routes.BOOK_DETAILS,
            arguments = listOf(
                navArgument("bookId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->

            val bookId =
                backStackEntry.arguments?.getLong("bookId") ?: return@composable

            val viewModel: BookDetailsViewModel = hiltViewModel()

            LaunchedEffect(bookId) {
                viewModel.loadBook(bookId)
            }

            BookDetailsScreen(
                uiState = viewModel.uiState.collectAsState().value,
                onEditClick = { id ->
                    navController.navigate(Routes.editBook(id))
                }
            )
        }

        composable(
            route = Routes.EDIT_BOOK,
            arguments = listOf(
                navArgument("bookId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->

            val bookId =
                backStackEntry.arguments?.getLong("bookId") ?: return@composable

            EditBookScreen(
                bookId = bookId,
                onBookUpdated = {
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
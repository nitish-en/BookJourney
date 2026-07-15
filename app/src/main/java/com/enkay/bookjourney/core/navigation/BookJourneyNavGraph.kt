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
import com.enkay.bookjourney.feature.library.ui.viewmodel.ReadBookViewModel
import com.enkay.bookjourney.feature.library.ui.event.ReadBookUiEvent
import com.enkay.bookjourney.feature.statistics.ui.screen.StatisticsScreen
import com.enkay.bookjourney.feature.statistics.ui.model.StatisticsCategory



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

                onContinueReadingClick = { book ->

                    navController.navigate(
                        Routes.bookDetails(book.id)
                    )

                },

                onJournalClick = {},

                onStatisticsClick = {

                    navController.navigate(
                        Routes.STATISTICS
                    )

                },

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

                onNavigateToImportBook = {

                    navController.navigate(Routes.IMPORT_BOOK)

                },

                onNavigateToBook = {

                    navController.navigate(
                        Routes.bookDetails(it)
                    )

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

        composable(
            route = Routes.BOOK_DETAILS,
            arguments = listOf(
                navArgument("bookId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->

            val bookId =
                backStackEntry.arguments?.getLong("bookId")
                    ?: return@composable

            val viewModel: BookDetailsViewModel =
                hiltViewModel()


            BookDetailsScreen(

                uiState = viewModel.uiState.collectAsState().value,

                onEditClick = { id ->

                    navController.navigate(
                        Routes.editBook(id)
                    )

                },

                onReadClick = { id ->

                    navController.navigate(
                        Routes.readBook(id)
                    )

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
        ) {

            EditBookScreen(

                onBookUpdated = {

                    navController.popBackStack()

                },

                onBookDeleted = {

                    navController.popBackStack(
                        Routes.LIBRARY,
                        false
                    )

                },

                onBack = {

                    navController.popBackStack()

                }

            )
        }

        composable(

            route = Routes.READ_BOOK,

            arguments = listOf(

                navArgument("bookId") {

                    type = NavType.LongType

                }

            )

        ) {

            val viewModel: ReadBookViewModel =
                hiltViewModel()

            val uiState by
            viewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {

                viewModel.events.collect { event ->

                    when (event) {

                        ReadBookUiEvent.Success -> {

                            navController.popBackStack()

                        }

                    }

                }

            }

            ReadBookScreen(

                uiState = uiState,

                onPagesChanged =
                    viewModel::onPagesChanged,

                onDirectionChanged =
                    viewModel::onDirectionChanged,

                onSave =
                    viewModel::saveReading,

                onBack = {

                    navController.popBackStack()

                }

            )

        }

        composable(Routes.STATISTICS) {

            StatisticsScreen(

                onBack = {

                    navController.popBackStack()

                },

                onStatisticClick = { category ->

                    when (category) {

                        StatisticsCategory.DROPPED -> {

                            navController.navigate(
                                Routes.DROPPED_BOOKS
                            )

                        }

                        StatisticsCategory.READING -> {}

                        StatisticsCategory.COMPLETED -> {}

                        StatisticsCategory.TO_READ -> {}

                        StatisticsCategory.TOTAL_BOOKS -> {}

                        StatisticsCategory.PAGES_READ -> {}

                        StatisticsCategory.SESSIONS -> {}

                        StatisticsCategory.AVERAGE_PAGES -> {}

                    }

                }

            )

        }

        composable(Routes.DROPPED_BOOKS) {

            DroppedBooksScreen(

                onBack = {

                    navController.popBackStack()

                }

            )

        }

        composable(Routes.IMPORT_BOOK) {

            ImportBookScreen(

                onBack = {
                    navController.popBackStack()
                },

                onEpubSelected = {

                    navController.popBackStack()

                }

            )

        }

        composable(

            route = Routes.READER,

            arguments = listOf(

                navArgument("bookId") {

                    type = NavType.LongType

                }

            )

        ) {

            val id =
                it.arguments!!.getLong("bookId")

/*            ReaderScreen(

                bookId = id,

                onBack = {

                    navController.popBackStack()

                }

            )*/

        }
    }
}
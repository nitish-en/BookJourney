package com.enkay.bookjourney.feature.dashboard.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.model.ReadingStatus
import com.enkay.bookjourney.domain.result.authentication.GetLoggedInUserResult
import com.enkay.bookjourney.domain.usecase.authentication.GetLoggedInUserUseCase
import com.enkay.bookjourney.domain.usecase.authentication.GetUserByUsernameUseCase
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import com.enkay.bookjourney.feature.dashboard.ui.state.DashboardUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(

    private val getLoggedInUserUseCase: GetLoggedInUserUseCase,

    private val getUserByUsernameUseCase: GetUserByUsernameUseCase,

    private val libraryUseCases: LibraryUseCases

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(DashboardUiState())

    val uiState =
        _uiState.asStateFlow()

    init {

        loadDashboard()

        observeCurrentReadingBook()

    }

    private fun loadDashboard() {

        viewModelScope.launch {

            when (

                val result = getLoggedInUserUseCase()

            ) {

                is GetLoggedInUserResult.LoggedIn -> {

                    val user =

                        getUserByUsernameUseCase(
                            result.username
                        )

                    _uiState.value = DashboardUiState(

                        greeting = getGreeting(),

                        fullName = user?.fullName ?: ""

                    )

                }

                GetLoggedInUserResult.NotLoggedIn -> {

                    _uiState.value = DashboardUiState(

                        greeting = getGreeting(),

                        fullName = ""

                    )

                }

            }

        }

    }

    private fun observeCurrentReadingBook() {

        viewModelScope.launch {

            libraryUseCases.getBooks()

                .collectLatest { books ->

                    val currentBook =

                        books

                            .filter {

                                it.status == ReadingStatus.READING

                            }

                            .maxByOrNull {

                                it.updatedAt

                            }

                    _uiState.value =

                        _uiState.value.copy(

                            currentReadingBook = currentBook

                        )

                }

        }

    }

    private fun getGreeting(): String {

        return when (

            Calendar.getInstance().get(
                Calendar.HOUR_OF_DAY
            )

        ) {

            in 0..11 -> "Good Morning ☀️"

            in 12..16 -> "Good Afternoon 🌤️"

            else -> "Good Evening 🌙"

        }

    }

}
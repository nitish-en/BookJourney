package com.enkay.bookjourney.feature.dashboard.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.result.authentication.GetLoggedInUserResult
import com.enkay.bookjourney.domain.usecase.authentication.GetLoggedInUserUseCase
import com.enkay.bookjourney.domain.usecase.authentication.GetUserByUsernameUseCase
import com.enkay.bookjourney.feature.dashboard.ui.state.DashboardUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(

    private val getLoggedInUserUseCase: GetLoggedInUserUseCase,

    private val getUserByUsernameUseCase: GetUserByUsernameUseCase

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(DashboardUiState())

    val uiState =
        _uiState.asStateFlow()

    init {

        loadDashboard()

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

                        fullName = user?.fullName ?: "",

                        continueReadingText = "No active book"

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
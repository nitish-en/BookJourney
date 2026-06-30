package com.enkay.bookjourney.feature.splash.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.result.authentication.GetLoggedInUserResult
import com.enkay.bookjourney.domain.usecase.authentication.GetLoggedInUserUseCase
import com.enkay.bookjourney.feature.splash.ui.event.SplashUiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(

    private val getLoggedInUserUseCase: GetLoggedInUserUseCase

) : ViewModel() {

    private val _events =
        MutableSharedFlow<SplashUiEvent>()

    val events =
        _events.asSharedFlow()

    fun startSplash() {

        viewModelScope.launch {

            delay(2000)

            when (getLoggedInUserUseCase()) {

                is GetLoggedInUserResult.LoggedIn -> {

                    _events.emit(
                        SplashUiEvent.NavigateToDashboard
                    )

                }

                GetLoggedInUserResult.NotLoggedIn -> {

                    _events.emit(
                        SplashUiEvent.NavigateToLogin
                    )

                }

            }

        }

    }

}
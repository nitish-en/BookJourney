package com.enkay.bookjourney.feature.authentication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.core.validation.LoginValidationResult
import com.enkay.bookjourney.core.validation.LoginValidator
import com.enkay.bookjourney.domain.usecase.authentication.LoginUserUseCase
import com.enkay.bookjourney.domain.result.authentication.LoginResult
import com.enkay.bookjourney.feature.authentication.ui.event.LoginUiEvent
import com.enkay.bookjourney.feature.authentication.ui.state.LoginUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(

    private val loginUserUseCase: LoginUserUseCase

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(LoginUiState())

    val uiState: StateFlow<LoginUiState> =
        _uiState.asStateFlow()

    private val _events =
        MutableSharedFlow<LoginUiEvent>()

    val events =
        _events.asSharedFlow()

    fun onUsernameChanged(value: String) {

        _uiState.value =
            _uiState.value.copy(
                username = value
            )

    }

    fun onPasswordChanged(value: String) {

        _uiState.value =
            _uiState.value.copy(
                password = value
            )

    }

    fun login() {

        val state = _uiState.value

        when (

            val result = LoginValidator.validate(

                username = state.username,

                password = state.password

            )

        ) {

            is LoginValidationResult.Error -> {

                _uiState.value = state.copy(
                    error = result.message
                )

            }

            LoginValidationResult.Success -> {

                viewModelScope.launch {

                    _uiState.value = state.copy(
                        isLoading = true,
                        error = null
                    )

                    when (

                        val result = loginUserUseCase(

                            username = state.username,

                            password = state.password

                        )

                    ) {

                        is LoginResult.Success -> {

                            _uiState.value = state.copy(
                                error = null
                            )

                            _events.emit(
                                LoginUiEvent.LoginSuccess
                            )

                        }

                        is LoginResult.Error -> {

                            _uiState.value = state.copy(
                                error = result.message
                            )

                        }

                    }

                }

            }

        }

    }

}
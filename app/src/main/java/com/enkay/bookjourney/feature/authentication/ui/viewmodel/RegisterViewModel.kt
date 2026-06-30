package com.enkay.bookjourney.feature.authentication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.core.validation.RegistrationValidationResult
import com.enkay.bookjourney.core.validation.RegistrationValidator
import com.enkay.bookjourney.domain.model.RegisterUser
import com.enkay.bookjourney.domain.result.authentication.RegisterResult
import com.enkay.bookjourney.domain.usecase.authentication.RegisterUserUseCase
import com.enkay.bookjourney.feature.authentication.ui.state.RegisterUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.enkay.bookjourney.feature.authentication.ui.event.RegisterUiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(

    private val registerUserUseCase: RegisterUserUseCase

) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())

    val uiState: StateFlow<RegisterUiState> =
        _uiState.asStateFlow()

    private val _events =
        MutableSharedFlow<RegisterUiEvent>()

    val events =
        _events.asSharedFlow()

    fun onFullNameChanged(value: String) {
        _uiState.value = _uiState.value.copy(fullName = value)
    }

    fun onUsernameChanged(value: String) {
        _uiState.value = _uiState.value.copy(username = value)
    }

    fun onPasswordChanged(value: String) {
        _uiState.value = _uiState.value.copy(password = value)
    }

    fun onConfirmPasswordChanged(value: String) {
        _uiState.value = _uiState.value.copy(confirmPassword = value)
    }

    fun register() {

        val state = uiState.value

        when (
            val result = RegistrationValidator.validate(
                fullName = state.fullName,
                username = state.username,
                password = state.password,
                confirmPassword = state.confirmPassword
            )
        ) {

            is RegistrationValidationResult.Error -> {

                _uiState.value = state.copy(
                    error = result.message
                )

            }

            RegistrationValidationResult.Success -> {

                viewModelScope.launch {

                    when (

                        val result = registerUserUseCase(

                            RegisterUser(

                                fullName = state.fullName,

                                username = state.username,

                                password = state.password

                            )

                        )

                    ) {

                        RegisterResult.Success -> {

                            _uiState.value = state.copy(
                                error = null
                            )

                            _events.emit(
                                RegisterUiEvent.RegistrationSuccess
                            )

                        }

                        is RegisterResult.Error -> {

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
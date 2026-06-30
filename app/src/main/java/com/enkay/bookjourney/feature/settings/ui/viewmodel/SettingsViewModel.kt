package com.enkay.bookjourney.feature.settings.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.result.authentication.LogoutResult
import com.enkay.bookjourney.domain.usecase.authentication.LogoutUseCase
import com.enkay.bookjourney.feature.settings.ui.event.SettingsUiEvent
import com.enkay.bookjourney.feature.settings.ui.state.SettingsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(

    private val logoutUseCase: LogoutUseCase

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(SettingsUiState())

    val uiState =
        _uiState.asStateFlow()

    private val _events =
        MutableSharedFlow<SettingsUiEvent>()

    val events =
        _events.asSharedFlow()

    fun logout() {

        viewModelScope.launch {

            logoutUseCase()

            _events.emit(
                SettingsUiEvent.LogoutSuccess
            )
        }
    }

}
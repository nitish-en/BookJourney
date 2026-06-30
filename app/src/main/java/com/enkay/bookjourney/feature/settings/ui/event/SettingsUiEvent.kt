package com.enkay.bookjourney.feature.settings.ui.event

sealed interface SettingsUiEvent {

    data object LogoutSuccess : SettingsUiEvent

}
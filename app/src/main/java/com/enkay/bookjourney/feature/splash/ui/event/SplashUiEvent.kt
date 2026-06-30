package com.enkay.bookjourney.feature.splash.ui.event

sealed interface SplashUiEvent {

    data object NavigateToLogin : SplashUiEvent

    data object NavigateToDashboard : SplashUiEvent
}
package com.enkay.bookjourney.feature.authentication.ui.event

sealed interface RegisterUiEvent {

    data object RegistrationSuccess : RegisterUiEvent

}
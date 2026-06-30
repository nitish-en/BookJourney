package com.enkay.bookjourney.feature.authentication.ui.event

sealed interface LoginUiEvent {

    data object LoginSuccess : LoginUiEvent

}
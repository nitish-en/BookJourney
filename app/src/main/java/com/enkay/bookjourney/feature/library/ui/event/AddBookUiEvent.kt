package com.enkay.bookjourney.feature.library.ui.event

sealed interface AddBookUiEvent {

    data object BookSaved : AddBookUiEvent

}
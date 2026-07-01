package com.enkay.bookjourney.feature.library.ui.event

sealed interface EditBookUiEvent {

    data object BookUpdated : EditBookUiEvent

    data object BookDeleted : EditBookUiEvent

}
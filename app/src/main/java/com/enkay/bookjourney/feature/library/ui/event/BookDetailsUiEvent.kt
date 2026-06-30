package com.enkay.bookjourney.feature.library.ui.event

sealed interface BookDetailsUiEvent {

    data object NavigateBack : BookDetailsUiEvent

    data class NavigateToEditBook(

        val bookId: Long

    ) : BookDetailsUiEvent

    data object BookDeleted : BookDetailsUiEvent

}
package com.enkay.bookjourney.feature.library.ui.event

sealed interface LibraryUiEvent {

    data object NavigateToAddBook : LibraryUiEvent

    data class NavigateToBook(

        val bookId: Long

    ) : LibraryUiEvent

}
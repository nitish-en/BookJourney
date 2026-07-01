package com.enkay.bookjourney.feature.library.ui.state

import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.model.ReadingSession

data class BookDetailsUiState(

    val isLoading: Boolean = true,

    val book: Book? = null,

    val error: String? = null,

    val readingHistory: List<ReadingSession> = emptyList()

)
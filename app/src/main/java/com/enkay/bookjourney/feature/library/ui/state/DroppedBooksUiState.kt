package com.enkay.bookjourney.feature.library.ui.state

import com.enkay.bookjourney.domain.model.Book

data class DroppedBooksUiState(

    val books: List<Book> = emptyList(),

    val isLoading: Boolean = true,

    val error: String? = null

)
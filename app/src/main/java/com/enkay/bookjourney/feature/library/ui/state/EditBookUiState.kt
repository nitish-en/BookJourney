package com.enkay.bookjourney.feature.library.ui.state

data class EditBookUiState(

    val bookId: Long = 0,

    val title: String = "",

    val author: String = "",

    val totalPages: String = "",

    val error: String? = null,

    val isLoading: Boolean = true,

    val isSaving: Boolean = false,

    val adjustCurrentPage: Boolean = false,

    val currentPage: String = ""

)
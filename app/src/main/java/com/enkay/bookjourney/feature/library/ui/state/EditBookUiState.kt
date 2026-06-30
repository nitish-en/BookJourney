package com.enkay.bookjourney.feature.library.ui.state

data class EditBookUiState(
    val title: String = "",
    val author: String = "",
    val totalPages: String = "",
    val currentPage: String = ""
)
package com.enkay.bookjourney.feature.library.ui.state

data class AddBookUiState(

    val title: String = "",

    val author: String = "",

    val totalPages: String = "",

    val error: String? = null,

    val isSaving: Boolean = false

)
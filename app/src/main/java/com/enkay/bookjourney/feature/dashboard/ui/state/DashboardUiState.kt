package com.enkay.bookjourney.feature.dashboard.ui.state

import com.enkay.bookjourney.domain.model.Book

data class DashboardUiState(

    val greeting: String = "",

    val fullName: String = "",

    val currentReadingBook: Book? = null

)
package com.enkay.bookjourney.feature.statistics.ui.state

import com.enkay.bookjourney.domain.model.LibraryStatistics

data class StatisticsUiState(

    val isLoading: Boolean = true,

    val statistics: LibraryStatistics = LibraryStatistics(),

    val error: String? = null

)
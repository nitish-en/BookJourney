package com.enkay.bookjourney.feature.reader.viewmodel

import com.enkay.bookjourney.feature.reader.theme.ReaderPreferences

data class ReaderUiState(

    val showToolbar: Boolean = false,

    val showSettings: Boolean = false,

    val preferences: ReaderPreferences = ReaderPreferences()

)
package com.enkay.bookjourney.feature.authentication.ui.state

data class LoginUiState(

    val username: String = "",

    val password: String = "",

    val isLoading: Boolean = false,

    val error: String? = null

)
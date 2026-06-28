package com.enkay.bookjourney.feature.authentication.ui.state

data class RegisterUiState(

    val fullName: String = "",

    val username: String = "",

    val password: String = "",

    val confirmPassword: String = "",

    val isLoading: Boolean = false,

    val error: String? = null,

    val registrationSuccessful: Boolean = false
)
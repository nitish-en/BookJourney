package com.enkay.bookjourney.core.validation

sealed interface LoginValidationResult {

    data object Success : LoginValidationResult

    data class Error(
        val message: String
    ) : LoginValidationResult
}
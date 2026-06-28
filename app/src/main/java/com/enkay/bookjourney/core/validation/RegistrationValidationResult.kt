package com.enkay.bookjourney.core.validation

sealed interface RegistrationValidationResult {

    data object Success : RegistrationValidationResult

    data class Error(
        val message: String
    ) : RegistrationValidationResult
}
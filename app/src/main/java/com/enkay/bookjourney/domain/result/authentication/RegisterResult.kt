package com.enkay.bookjourney.domain.result.authentication

sealed interface RegisterResult {

    data object Success : RegisterResult

    data class Error(
        val message: String
    ) : RegisterResult
}
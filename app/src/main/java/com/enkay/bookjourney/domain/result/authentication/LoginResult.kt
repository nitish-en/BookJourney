package com.enkay.bookjourney.domain.result.authentication

sealed interface LoginResult {

    data class Success(
        val username: String
    ) : LoginResult

    data class Error(
        val message: String
    ) : LoginResult
}
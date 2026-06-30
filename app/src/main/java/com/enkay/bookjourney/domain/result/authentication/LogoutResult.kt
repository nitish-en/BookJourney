package com.enkay.bookjourney.domain.result.authentication

sealed interface LogoutResult {

    data object Success : LogoutResult

}
package com.enkay.bookjourney.domain.result.authentication

sealed interface GetLoggedInUserResult {

    data class LoggedIn(
        val username: String
    ) : GetLoggedInUserResult

    data object NotLoggedIn : GetLoggedInUserResult

}
package com.enkay.bookjourney.domain.usecase.authentication

import com.enkay.bookjourney.data.datastore.SessionManager
import com.enkay.bookjourney.domain.result.authentication.GetLoggedInUserResult
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class GetLoggedInUserUseCase @Inject constructor(

    private val sessionManager: SessionManager

) {

    suspend operator fun invoke(): GetLoggedInUserResult {

        val username =
            sessionManager.loggedInUser.first()

        return if (username == null) {

            GetLoggedInUserResult.NotLoggedIn

        } else {

            GetLoggedInUserResult.LoggedIn(
                username
            )

        }

    }

}
package com.enkay.bookjourney.domain.usecase.authentication

import com.enkay.bookjourney.data.datastore.SessionManager
import com.enkay.bookjourney.domain.repository.UserRepository
import com.enkay.bookjourney.domain.result.authentication.LoginResult
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(

    private val repository: UserRepository,

    private val sessionManager: SessionManager

) {

    suspend operator fun invoke(
        username: String,
        password: String
    ): LoginResult {

        val user = repository.login(
            username = username,
            password = password
        )

        return if (user != null) {

            sessionManager.saveLoggedInUser(
                user.username
            )

            LoginResult.Success(
                username = user.username
            )

        } else {

            LoginResult.Error(
                message = "Invalid username or password."
            )

        }

    }

}
package com.enkay.bookjourney.domain.usecase.authentication

import com.enkay.bookjourney.domain.model.RegisterUser
import com.enkay.bookjourney.domain.repository.UserRepository
import com.enkay.bookjourney.domain.result.authentication.RegisterResult
import javax.inject.Inject

class RegisterUserUseCase @Inject constructor(

    private val repository: UserRepository

) {

    suspend operator fun invoke(
        registerUser: RegisterUser
    ): RegisterResult {

        val existingUser =
            repository.getUserByUsername(
                registerUser.username
            )

        if (existingUser != null) {

            return RegisterResult.Error(
                "Username already exists."
            )

        }

        repository.registerUser(
            registerUser
        )

        return RegisterResult.Success
    }

}
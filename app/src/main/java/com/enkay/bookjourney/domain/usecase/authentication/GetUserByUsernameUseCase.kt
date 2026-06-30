package com.enkay.bookjourney.domain.usecase.authentication

import com.enkay.bookjourney.domain.model.User
import com.enkay.bookjourney.domain.repository.UserRepository
import javax.inject.Inject

class GetUserByUsernameUseCase @Inject constructor(

    private val repository: UserRepository

) {

    suspend operator fun invoke(
        username: String
    ): User? {

        return repository.getUserByUsername(
            username
        )

    }

}
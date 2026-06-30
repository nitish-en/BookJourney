package com.enkay.bookjourney.domain.repository

import com.enkay.bookjourney.domain.model.RegisterUser
import com.enkay.bookjourney.domain.model.User

interface UserRepository {

    suspend fun registerUser(
        user: RegisterUser
    )

    suspend fun getUserByUsername(
        username: String
    ): User?

    suspend fun login(
        username: String,
        password: String
    ): User?

}
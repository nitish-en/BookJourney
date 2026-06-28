package com.enkay.bookjourney.domain.repository

import com.enkay.bookjourney.domain.model.RegisterUser
import com.enkay.bookjourney.feature.authentication.data.entity.UserEntity

interface UserRepository {

    suspend fun registerUser(
        user: RegisterUser
    )

    suspend fun getUserByUsername(
        username: String
    ): UserEntity?

    suspend fun login(
        username: String,
        password: String
    ): UserEntity?
}
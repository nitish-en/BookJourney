package com.enkay.bookjourney.feature.authentication.data.repository

import com.enkay.bookjourney.data.local.entity.UserEntity

interface UserRepository {

    suspend fun registerUser(
        user: UserEntity
    )

    suspend fun getUserByUsername(
        username: String
    ): UserEntity?

}
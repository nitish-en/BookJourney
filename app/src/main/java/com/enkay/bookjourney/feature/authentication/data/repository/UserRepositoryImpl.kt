package com.enkay.bookjourney.feature.authentication.data.repository

import com.enkay.bookjourney.data.local.dao.UserDao
import com.enkay.bookjourney.data.local.entity.UserEntity

class UserRepositoryImpl(
    private val userDao: UserDao
) : UserRepository {

    override suspend fun registerUser(
        user: UserEntity
    ) {
        userDao.insertUser(user)
    }

    override suspend fun getUserByUsername(
        username: String
    ): UserEntity? {
        return userDao.getUserByUsername(username)
    }
}
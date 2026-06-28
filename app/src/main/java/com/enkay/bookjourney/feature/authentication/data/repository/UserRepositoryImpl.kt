package com.enkay.bookjourney.feature.authentication.data.repository

import com.enkay.bookjourney.core.security.PasswordUtils
import com.enkay.bookjourney.feature.authentication.data.dao.UserDao
import com.enkay.bookjourney.feature.authentication.data.entity.UserEntity
import com.enkay.bookjourney.feature.authentication.data.mapper.UserMapper
import com.enkay.bookjourney.domain.model.RegisterUser
import com.enkay.bookjourney.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(

    private val userDao: UserDao

) : UserRepository {

    override suspend fun registerUser(
        user: RegisterUser
    ) {

        userDao.insertUser(
            UserMapper.toEntity(user)
        )

    }

    override suspend fun getUserByUsername(
        username: String
    ): UserEntity? {

        return userDao.getUserByUsername(username)

    }

    override suspend fun login(
        username: String,
        password: String
    ): UserEntity? {

        val user = userDao.getUserByUsername(username)
            ?: return null

        val hashedPassword = PasswordUtils.hash(password)

        return if (user.passwordHash == hashedPassword) {
            user
        } else {
            null
        }
    }

}
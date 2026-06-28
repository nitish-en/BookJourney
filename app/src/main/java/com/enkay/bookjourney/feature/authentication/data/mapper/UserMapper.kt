package com.enkay.bookjourney.feature.authentication.data.mapper

import com.enkay.bookjourney.core.security.PasswordUtils
import com.enkay.bookjourney.feature.authentication.data.entity.UserEntity
import com.enkay.bookjourney.domain.model.RegisterUser

object UserMapper {

    fun toEntity(
        registerUser: RegisterUser
    ): UserEntity {

        return UserEntity(

            fullName = registerUser.fullName,

            username = registerUser.username,

            passwordHash = PasswordUtils.hash(
                registerUser.password
            )

        )

    }

}
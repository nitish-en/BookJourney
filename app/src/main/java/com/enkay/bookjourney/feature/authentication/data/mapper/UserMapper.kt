package com.enkay.bookjourney.feature.authentication.data.mapper

import com.enkay.bookjourney.core.security.PasswordUtils
import com.enkay.bookjourney.feature.authentication.data.entity.UserEntity
import com.enkay.bookjourney.domain.model.RegisterUser
import com.enkay.bookjourney.domain.model.User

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

    fun toDomain(
        entity: UserEntity
    ): User {

        return User(

            id = entity.id,

            fullName = entity.fullName,

            username = entity.username,

            passwordHash = PasswordUtils.hash(
                entity.passwordHash
            )

        )

    }

}
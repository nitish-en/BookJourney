package com.enkay.bookjourney.feature.authentication.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "users",
    indices = [
        Index(value = ["username"], unique = true)
    ]
)
data class UserEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val fullName: String,

    val username: String,

    val passwordHash: String,

    val biometricEnabled: Boolean = false,

    val createdAt: Long = System.currentTimeMillis()
)
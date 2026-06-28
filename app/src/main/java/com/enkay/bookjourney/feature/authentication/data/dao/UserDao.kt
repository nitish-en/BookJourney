package com.enkay.bookjourney.feature.authentication.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.enkay.bookjourney.feature.authentication.data.entity.UserEntity

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertUser(
        user: UserEntity
    )

    @Query(
        "SELECT * FROM users WHERE username = :username LIMIT 1"
    )
    suspend fun getUserByUsername(
        username: String
    ): UserEntity?

}
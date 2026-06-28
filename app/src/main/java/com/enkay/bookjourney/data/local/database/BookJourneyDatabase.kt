package com.enkay.bookjourney.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.enkay.bookjourney.data.local.dao.UserDao
import com.enkay.bookjourney.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class BookJourneyDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

}
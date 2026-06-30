package com.enkay.bookjourney.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.enkay.bookjourney.feature.authentication.data.dao.UserDao
import com.enkay.bookjourney.feature.authentication.data.entity.UserEntity
import com.enkay.bookjourney.feature.library.data.dao.BookDao
import com.enkay.bookjourney.feature.library.data.entity.BookEntity

@Database(
    entities = [
        UserEntity::class,
        BookEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class BookJourneyDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

    abstract fun bookDao(): BookDao

}
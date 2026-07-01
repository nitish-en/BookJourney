package com.enkay.bookjourney.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.enkay.bookjourney.feature.authentication.data.dao.UserDao
import com.enkay.bookjourney.feature.authentication.data.entity.UserEntity
import com.enkay.bookjourney.feature.library.data.dao.BookDao
import com.enkay.bookjourney.feature.library.data.dao.ReadingSessionDao
import com.enkay.bookjourney.feature.library.data.entity.BookEntity
import com.enkay.bookjourney.feature.library.data.entity.ReadingSessionEntity

@Database(
    entities = [

        UserEntity::class,

        BookEntity::class,

        ReadingSessionEntity::class

    ],
    version = 1,
    exportSchema = true
)
abstract class BookJourneyDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

    abstract fun bookDao(): BookDao

    abstract fun readingSessionDao(): ReadingSessionDao

}
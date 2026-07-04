package com.enkay.bookjourney.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.enkay.bookjourney.feature.authentication.data.dao.UserDao
import com.enkay.bookjourney.feature.authentication.data.entity.UserEntity
import com.enkay.bookjourney.feature.library.data.dao.BookDao
import com.enkay.bookjourney.feature.library.data.dao.ReadingSessionDao
import com.enkay.bookjourney.feature.library.data.entity.BookEntity
import com.enkay.bookjourney.feature.library.data.entity.ReadingSessionEntity
import androidx.room.TypeConverters
import com.enkay.bookjourney.data.local.converter.BookFileTypeConverter



@Database(
    entities = [

        UserEntity::class,

        BookEntity::class,

        ReadingSessionEntity::class

    ],
    version = 2,
    exportSchema = true
)
@TypeConverters(BookFileTypeConverter::class)
abstract class BookJourneyDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

    abstract fun bookDao(): BookDao

    abstract fun readingSessionDao(): ReadingSessionDao

}
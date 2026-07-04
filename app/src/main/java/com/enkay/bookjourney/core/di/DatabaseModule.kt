package com.enkay.bookjourney.core.di

import android.content.Context
import androidx.room.Room
import com.enkay.bookjourney.data.local.database.BookJourneyDatabase
import com.enkay.bookjourney.feature.authentication.data.dao.UserDao
import com.enkay.bookjourney.feature.library.data.dao.BookDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.enkay.bookjourney.feature.library.data.dao.ReadingSessionDao
import com.enkay.bookjourney.data.local.database.MIGRATION_1_2


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): BookJourneyDatabase {

        return Room.databaseBuilder(
            context,
            BookJourneyDatabase::class.java,
            "book_journey.db"
        )
            .addMigrations(MIGRATION_1_2)
            .fallbackToDestructiveMigration(false)
            .build()

    }

    @Provides
    @Singleton
    fun provideUserDao(
        database: BookJourneyDatabase
    ): UserDao {

        return database.userDao()

    }

    @Provides
    @Singleton
    fun provideBookDao(
        database: BookJourneyDatabase
    ): BookDao {

        return database.bookDao()

    }

    @Provides
    @Singleton
    fun provideReadingSessionDao(

        database: BookJourneyDatabase

    ): ReadingSessionDao {

        return database.readingSessionDao()

    }

}
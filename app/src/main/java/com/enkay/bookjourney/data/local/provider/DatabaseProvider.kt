package com.enkay.bookjourney.data.local.provider

import android.content.Context
import androidx.room.Room
import com.enkay.bookjourney.data.local.database.BookJourneyDatabase

object DatabaseProvider {

    @Volatile
    private var INSTANCE: BookJourneyDatabase? = null

    fun getDatabase(
        context: Context
    ): BookJourneyDatabase {

        return INSTANCE ?: synchronized(this) {

            val instance = Room.databaseBuilder(
                context.applicationContext,
                BookJourneyDatabase::class.java,
                "book_journey.db"
            )
                .fallbackToDestructiveMigration(false)
                .build()

            INSTANCE = instance

            instance
        }
    }
}
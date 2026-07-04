package com.enkay.bookjourney.data.local.database

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1, 2) {

    override fun migrate(database: SupportSQLiteDatabase) {

        database.execSQL(
            """
            ALTER TABLE books
            ADD COLUMN fileType TEXT NOT NULL DEFAULT 'MANUAL'
            """.trimIndent()
        )

        database.execSQL(
            """
            ALTER TABLE books
            ADD COLUMN documentUri TEXT
            """.trimIndent()
        )

        database.execSQL(
            """
            ALTER TABLE books
            ADD COLUMN lastReadingLocation TEXT
            """.trimIndent()
        )
    }
}
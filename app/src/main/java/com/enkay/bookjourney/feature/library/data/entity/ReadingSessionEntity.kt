package com.enkay.bookjourney.feature.library.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "reading_sessions"
)
data class ReadingSessionEntity(

    @PrimaryKey(autoGenerate = true)

    val id: Long = 0,

    val bookId: Long,

    val direction: String,

    val startPage: Int,

    val endPage: Int,

    val pagesRead: Int,

    val createdAt: Long

)
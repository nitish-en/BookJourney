package com.enkay.bookjourney.feature.library.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.enkay.bookjourney.domain.model.BookFileType

@Entity(tableName = "books")
data class BookEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val title: String,

    val author: String,

    val totalPages: Int,

    val currentPage: Int,

    val coverImage: String?,

    val fileType: BookFileType = BookFileType.MANUAL,

    val documentUri: String? = null,

    val lastReadingLocation: String? = null,

    val status: String,

    val createdAt: Long,

    val updatedAt: Long

)
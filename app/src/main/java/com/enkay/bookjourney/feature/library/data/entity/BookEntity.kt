package com.enkay.bookjourney.feature.library.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(

    @PrimaryKey(autoGenerate = true)

    val id: Long = 0,

    val title: String,

    val author: String,

    val totalPages: Int,

    val currentPage: Int,

    val coverImage: String?,

    val status: String,

    val createdAt: Long,

    val updatedAt: Long

)
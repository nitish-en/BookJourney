package com.enkay.bookjourney.domain.model

data class Book(

    val id: Long = 0,

    val title: String,

    val author: String,

    val totalPages: Int,

    val currentPage: Int = 0,

    val coverImage: String? = null,

    val fileType: BookFileType = BookFileType.MANUAL,

    val documentUri: String? = null,

    val lastReadingLocation: String? = null,

    val status: ReadingStatus = ReadingStatus.TO_READ,

    val createdAt: Long,

    val updatedAt: Long

)
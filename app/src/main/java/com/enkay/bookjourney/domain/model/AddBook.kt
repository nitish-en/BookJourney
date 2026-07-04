package com.enkay.bookjourney.domain.model

data class AddBook(

    val title: String,

    val author: String,

    val totalPages: Int,

    val coverImage: String? = null,

    val fileType: BookFileType = BookFileType.MANUAL,

    val documentUri: String? = null,

    val lastReadingLocation: String? = null

)
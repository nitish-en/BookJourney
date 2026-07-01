package com.enkay.bookjourney.domain.model

data class ReadingSession(

    val id: Long = 0,

    val bookId: Long,

    val direction: ReadingDirection,

    val startPage: Int,

    val endPage: Int,

    val pagesRead: Int,

    val createdAt: Long

)
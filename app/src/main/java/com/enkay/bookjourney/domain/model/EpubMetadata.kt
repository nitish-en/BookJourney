package com.enkay.bookjourney.domain.model

data class EpubMetadata(

    val title: String,

    val author: String,

    val language: String?,

    val publisher: String?,

    val coverImage: ByteArray?,

    val coverPath: String?,

    val totalPages: Int

)
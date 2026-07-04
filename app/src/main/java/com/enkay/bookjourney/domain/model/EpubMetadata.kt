package com.enkay.bookjourney.domain.model

data class EpubMetadata(

    val title: String,

    val author: String,

    val coverImage: ByteArray? = null

)
package com.enkay.bookjourney.feature.reader.data.parser

data class EpubMetadata(

    val title: String,

    val author: String,

    val language: String?,

    val publisher: String?,

    val coverPath: String?

)
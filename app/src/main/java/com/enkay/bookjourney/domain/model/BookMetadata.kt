package com.enkay.bookjourney.domain.model

data class BookMetadata(
    val title: String,
    val subtitle: String? = null,
    val description: String? = null,
    val authors: List<String> = emptyList(),
    val publishers: List<String> = emptyList(),
    val language: String? = null,
    val totalPages: Int? = null
)
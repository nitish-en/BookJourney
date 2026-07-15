package com.enkay.bookjourney.domain.mapper

import com.enkay.bookjourney.core.util.localizedOrNull
import org.readium.r2.shared.publication.Metadata
import com.enkay.bookjourney.domain.model.BookMetadata

fun Metadata.toBookMetadata(): BookMetadata {

    return BookMetadata(
        title = this.title ?: "Unknown Title",
        subtitle = this.localizedSubtitle.localizedOrNull(),
        description = this.description,
        authors = this.authors.map { it.name },
        publishers = this.publishers.map { it.name },
        language = this.language?.toString(),
        totalPages = this.numberOfPages
    )
}

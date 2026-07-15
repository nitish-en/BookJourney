package com.enkay.bookjourney.feature.reader.data.parser

import com.enkay.bookjourney.domain.model.EpubMetadata
import com.enkay.bookjourney.domain.repository.EpubMetadataExtractor
import com.enkay.bookjourney.feature.reader.bridge.ReadiumManager
import org.readium.r2.shared.publication.services.positions
import java.io.File
import javax.inject.Inject

class ReadiumEpubMetadataExtractor @Inject constructor(

    private val readiumManager: ReadiumManager

) : EpubMetadataExtractor {

    override suspend fun extract(

        file: File

    ): EpubMetadata {

        val publication =
            readiumManager.openPublication(file)

        val metadata =
            publication.metadata

        return EpubMetadata(

            title =
                metadata.title
                    ?: file.nameWithoutExtension,

            author =
                metadata.authors
                    .joinToString(", ") { it.name }
                    .ifBlank { "Unknown Author" },

            language =
                metadata.languages.firstOrNull(),

            publisher =
                metadata.publishers
                    .firstOrNull()
                    ?.name,

            coverImage = null,

            coverPath = null,

            totalPages = publication.positions().size

        )

    }

}
package com.enkay.bookjourney.domain.repository

import com.enkay.bookjourney.domain.model.EpubMetadata
import java.io.File

interface EpubMetadataExtractor {

    suspend fun extract(
        file: File
    ): EpubMetadata

}
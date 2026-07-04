package com.enkay.bookjourney.feature.reader.data.parser

import android.content.Context
import android.net.Uri
import com.enkay.bookjourney.feature.reader.data.parser.EpubMetadata
import com.enkay.bookjourney.domain.repository.EpubMetadataExtractor
import javax.inject.Inject

class ReadiumEpubMetadataExtractor @Inject constructor() :
    EpubMetadataExtractor {

    override suspend fun extract(

        context: Context,

        uri: Uri

    ): EpubMetadata {

        // Real implementation will come later

        return EpubMetadata(

            title = "Unknown Title",

            author = "Unknown Author"

        )

    }

}
package com.enkay.bookjourney.feature.library.data.epub

import android.content.Context
import android.net.Uri
import com.enkay.bookjourney.domain.model.EpubMetadata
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
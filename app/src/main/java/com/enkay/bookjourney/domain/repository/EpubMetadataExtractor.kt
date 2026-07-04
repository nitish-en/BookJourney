package com.enkay.bookjourney.domain.repository

import android.content.Context
import android.net.Uri
import com.enkay.bookjourney.domain.model.EpubMetadata

interface EpubMetadataExtractor {

    suspend fun extract(

        context: Context,

        uri: Uri

    ): EpubMetadata

}
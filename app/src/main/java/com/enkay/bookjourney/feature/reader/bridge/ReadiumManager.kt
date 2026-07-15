package com.enkay.bookjourney.feature.reader.bridge

import android.content.Context
import com.enkay.bookjourney.core.util.localizedOrNull
import com.enkay.bookjourney.domain.model.BookMetadata
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.readium.adapter.pdfium.document.PdfiumDocumentFactory
import org.readium.r2.shared.publication.Publication
import org.readium.r2.shared.util.Try
import org.readium.r2.shared.util.asset.AssetRetriever
import org.readium.r2.shared.util.http.DefaultHttpClient
import org.readium.r2.streamer.PublicationOpener
import org.readium.r2.streamer.parser.DefaultPublicationParser
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReadiumManager @Inject constructor(

    @ApplicationContext
    private val context: Context

) {

    private val httpClient = DefaultHttpClient()

    private val assetRetriever = AssetRetriever(
        context.contentResolver,
        httpClient
    )

    private val publicationParser = DefaultPublicationParser(
        context,
        httpClient,
        assetRetriever,
        PdfiumDocumentFactory(context),
        emptyList()
    )

    private val publicationOpener =
        PublicationOpener(publicationParser)

    suspend fun openPublication(
        file: File
    ): Publication = withContext(Dispatchers.IO) {

        val asset = when (val result = assetRetriever.retrieve(file)) {

            is Try.Success -> result.value

            is Try.Failure ->
                throw Exception(result.value.toString())
        }

        when (

            val result = publicationOpener.open(
                asset = asset,
                credentials = "",
                allowUserInteraction = true,
                onCreatePublication = {},
                warnings = null
            )

        ) {

            is Try.Success ->
                result.value

            is Try.Failure ->
                throw Exception(result.value.toString())
        }

    }

    suspend fun extractMetadata(file: File): BookMetadata {

        val publication = openPublication(file)

        val metadata = publication.metadata

        return BookMetadata(

            title = metadata.title ?: file.nameWithoutExtension,

            subtitle = metadata.localizedSubtitle?.localizedOrNull(),

            description = metadata.description,

            authors = metadata.authors.map { it.name },

            publishers = metadata.publishers.map { it.name },

            language = metadata.languages.firstOrNull(),

            totalPages = metadata.numberOfPages

        )
    }

}
package com.enkay.bookjourney.domain.usecase.library

import android.content.Context
import android.net.Uri
import com.enkay.bookjourney.domain.model.AddBook
import com.enkay.bookjourney.domain.model.BookFileType
import com.enkay.bookjourney.domain.repository.EpubMetadataExtractor
import javax.inject.Inject

class ImportEpubUseCase @Inject constructor(

    private val extractor: EpubMetadataExtractor,

    private val addBookUseCase: AddBookUseCase

) {

    suspend operator fun invoke(

        context: Context,

        uri: Uri

    ) {

        val metadata =

            extractor.extract(

                context,

                uri

            )

        addBookUseCase(

            AddBook(

                title = metadata.title,

                author = metadata.author,

                totalPages = 0,

                coverImage = null,

                fileType = BookFileType.EPUB,

                documentUri = uri.toString(),

                lastReadingLocation = null

            )

        )

    }

}
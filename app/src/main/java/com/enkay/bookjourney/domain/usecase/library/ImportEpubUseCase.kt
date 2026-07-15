package com.enkay.bookjourney.domain.usecase.library

import android.content.Context
import android.net.Uri
import com.enkay.bookjourney.domain.model.AddBook
import com.enkay.bookjourney.domain.model.BookFileType
import com.enkay.bookjourney.domain.repository.EpubMetadataExtractor
import javax.inject.Inject
import com.enkay.bookjourney.domain.usecase.reader.CopyBookToStorageUseCase


class ImportEpubUseCase @Inject constructor(

    private val copyBookToStorageUseCase: CopyBookToStorageUseCase,

    private val extractor: EpubMetadataExtractor,

    private val addBookUseCase: AddBookUseCase

) {

    suspend operator fun invoke(

        context: Context,

        uri: Uri

    ) {

        val localFile =

            copyBookToStorageUseCase(

                context,

                uri

            )

        val metadata =
            extractor.extract(localFile)

        addBookUseCase(

            AddBook(

                title = metadata.title,

                author = metadata.author,

                totalPages = metadata.totalPages,

                coverImage = null,

                fileType = BookFileType.EPUB,

                documentUri = localFile.absolutePath,

                lastReadingLocation = null

            )

        )

    }

}
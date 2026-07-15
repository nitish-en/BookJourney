package com.enkay.bookjourney.feature.reader.repository

import com.enkay.bookjourney.domain.repository.BookRepository
import com.enkay.bookjourney.domain.repository.ReaderRepository
import com.enkay.bookjourney.feature.reader.bridge.ReadiumManager
import org.readium.r2.shared.publication.Locator
import org.readium.r2.shared.publication.Publication
import java.io.File
import javax.inject.Inject
import kotlinx.coroutines.flow.first
import org.json.JSONObject

class ReaderRepositoryImpl @Inject constructor(

    private val readiumManager: ReadiumManager,
    private val bookRepository: BookRepository

) : ReaderRepository {

    override suspend fun openBook(
        file: File
    ): Publication {

        return readiumManager.openPublication(file)

    }

    override suspend fun saveLocator(
        bookId: Long,
        locator: Locator
    ) {

        val book =
            bookRepository.observeBook(bookId).first()
                ?: return

        val locatorJson =
            locator.toJSON().toString()

        bookRepository.updateBook(

            book.copy(

                lastReadingLocation = locatorJson,

                updatedAt = System.currentTimeMillis()

            )

        )

    }

    override suspend fun loadLocator(
        bookId: Long
    ): Locator? {

        val book =
            bookRepository.observeBook(bookId).first()
                ?: return null

        val json =
            book.lastReadingLocation
                ?: return null

        return try {

            Locator.fromJSON(
                JSONObject(json)
            )

        } catch (e: Exception) {

            null

        }

    }

}
package com.enkay.bookjourney.domain.repository

import java.io.File
import org.readium.r2.shared.publication.Publication
import org.readium.r2.shared.publication.Locator

interface ReaderRepository {

    suspend fun openBook(
        file: File
    ): Publication

    suspend fun saveLocator(
        bookId: Long,
        locator: Locator
    )

    suspend fun loadLocator(
        bookId: Long
    ): Locator?

}
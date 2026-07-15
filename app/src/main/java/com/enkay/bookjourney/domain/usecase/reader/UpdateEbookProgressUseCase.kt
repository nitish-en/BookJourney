package com.enkay.bookjourney.domain.usecase.reader

import com.enkay.bookjourney.domain.usecase.library.GetBookUseCase
import com.enkay.bookjourney.domain.usecase.library.UpdateBookUseCase
import kotlinx.coroutines.flow.first
import org.readium.r2.shared.publication.Locator
import javax.inject.Inject

class UpdateEbookProgressUseCase @Inject constructor(

    private val getBook: GetBookUseCase,

    private val updateBook: UpdateBookUseCase

) {

    suspend operator fun invoke(

        bookId: Long,

        locator: Locator

    ) {

        val book = getBook(bookId).first() ?: return

        val page = locator.locations.position ?: return

        updateBook(

            book.copy(

                currentPage = page,

                lastReadingLocation = locator.toJSON().toString(),

                updatedAt = System.currentTimeMillis()

            )

        )

    }

}
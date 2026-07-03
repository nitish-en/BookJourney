package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.model.ReadingDirection
import com.enkay.bookjourney.domain.model.ReadingSession
import javax.inject.Inject
import com.enkay.bookjourney.domain.model.ReadingStatus

class RecordReadingSessionUseCase @Inject constructor(

    private val addReadingSession: AddReadingSessionUseCase,

    private val updateBook: UpdateBookUseCase

) {

    suspend operator fun invoke(

        session: ReadingSession,

        book: Book

    ) {

        addReadingSession(session)

        val newPage =

            if (session.direction == ReadingDirection.FORWARD) {

                session.endPage.coerceAtMost(book.totalPages)

            } else {

                session.endPage.coerceAtLeast(0)

            }

        val newStatus =

            when {

                newPage <= 0 ->

                    ReadingStatus.TO_READ

                newPage >= book.totalPages ->

                    ReadingStatus.COMPLETED

                else ->

                    ReadingStatus.READING

            }

        updateBook(

            book.copy(

                currentPage = newPage,

                status = newStatus,

                updatedAt = System.currentTimeMillis()

            )

        )

    }

}
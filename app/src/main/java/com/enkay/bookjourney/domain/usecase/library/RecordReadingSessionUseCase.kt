package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.model.ReadingDirection
import com.enkay.bookjourney.domain.model.ReadingSession
import javax.inject.Inject

class RecordReadingSessionUseCase @Inject constructor(

    private val addReadingSession: AddReadingSessionUseCase,

    private val updateBook: UpdateBookUseCase

) {

    suspend operator fun invoke(

        session: ReadingSession,

        book: Book

    ) {

        addReadingSession(session)

        if (

            session.direction == ReadingDirection.FORWARD

        ) {

            updateBook(

                book.copy(

                    currentPage = session.endPage,

                    updatedAt = System.currentTimeMillis()

                )

            )

        }

    }

}
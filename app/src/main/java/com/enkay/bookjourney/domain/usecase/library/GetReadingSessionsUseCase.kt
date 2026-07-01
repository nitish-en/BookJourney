package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.repository.ReadingSessionRepository
import javax.inject.Inject

class GetReadingSessionsUseCase @Inject constructor(

    private val repository: ReadingSessionRepository

) {

    operator fun invoke(

        bookId: Long

    ) = repository.getSessionsForBook(bookId)

}
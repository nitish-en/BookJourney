package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.model.ReadingSession
import com.enkay.bookjourney.domain.repository.ReadingSessionRepository
import javax.inject.Inject

class AddReadingSessionUseCase @Inject constructor(

    private val repository: ReadingSessionRepository

) {

    suspend operator fun invoke(

        session: ReadingSession

    ) {

        repository.addSession(session)

    }

}
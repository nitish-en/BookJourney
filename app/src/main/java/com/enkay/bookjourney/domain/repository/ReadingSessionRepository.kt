package com.enkay.bookjourney.domain.repository

import com.enkay.bookjourney.domain.model.ReadingSession
import kotlinx.coroutines.flow.Flow

interface ReadingSessionRepository {

    suspend fun addSession(
        session: ReadingSession
    )

    fun getSessionsForBook(
        bookId: Long
    ): Flow<List<ReadingSession>>

    suspend fun getTotalReadingSessions(): Int

    suspend fun getTotalPagesRead(): Int

}
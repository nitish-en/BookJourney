package com.enkay.bookjourney.feature.library.data.repository

import com.enkay.bookjourney.domain.model.ReadingSession
import com.enkay.bookjourney.domain.repository.ReadingSessionRepository
import com.enkay.bookjourney.feature.library.data.dao.ReadingSessionDao
import com.enkay.bookjourney.feature.library.data.mapper.ReadingSessionMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ReadingSessionRepositoryImpl @Inject constructor(

    private val dao: ReadingSessionDao

) : ReadingSessionRepository {

    override suspend fun addSession(
        session: ReadingSession
    ) {

        dao.insertSession(

            ReadingSessionMapper.toEntity(
                session
            )

        )

    }

    override fun getSessionsForBook(
        bookId: Long
    ): Flow<List<ReadingSession>> {

        return dao.getSessionsForBook(bookId)

            .map { list ->

                list.map(

                    ReadingSessionMapper::toDomain

                )

            }

    }

    override suspend fun getTotalReadingSessions(): Int =
        dao.getTotalReadingSessions()

    override suspend fun getTotalPagesRead(): Int =
        dao.getTotalPagesRead()

}
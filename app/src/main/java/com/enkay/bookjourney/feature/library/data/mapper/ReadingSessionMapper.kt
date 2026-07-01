package com.enkay.bookjourney.feature.library.data.mapper

import com.enkay.bookjourney.domain.model.ReadingDirection
import com.enkay.bookjourney.domain.model.ReadingSession
import com.enkay.bookjourney.feature.library.data.entity.ReadingSessionEntity

object ReadingSessionMapper {

    fun toEntity(
        session: ReadingSession
    ) =
        ReadingSessionEntity(

            id = session.id,

            bookId = session.bookId,

            direction = session.direction.name,

            startPage = session.startPage,

            endPage = session.endPage,

            pagesRead = session.pagesRead,

            createdAt = session.createdAt

        )

    fun toDomain(
        entity: ReadingSessionEntity
    ) =
        ReadingSession(

            id = entity.id,

            bookId = entity.bookId,

            direction =
                ReadingDirection.valueOf(
                    entity.direction
                ),

            startPage = entity.startPage,

            endPage = entity.endPage,

            pagesRead = entity.pagesRead,

            createdAt = entity.createdAt

        )

}
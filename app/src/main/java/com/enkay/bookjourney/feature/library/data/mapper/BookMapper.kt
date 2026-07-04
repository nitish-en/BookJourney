package com.enkay.bookjourney.feature.library.data.mapper

import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.model.ReadingStatus
import com.enkay.bookjourney.feature.library.data.entity.BookEntity

object BookMapper {

    fun toEntity(
        book: Book
    ): BookEntity {

        return BookEntity(

            id = book.id,

            title = book.title,

            author = book.author,

            totalPages = book.totalPages,

            currentPage = book.currentPage,

            coverImage = book.coverImage,

            fileType = book.fileType,

            documentUri = book.documentUri,

            lastReadingLocation = book.lastReadingLocation,

            status = book.status.name,

            createdAt = book.createdAt,

            updatedAt = book.updatedAt

        )

    }

    fun toDomain(
        entity: BookEntity
    ): Book {

        return Book(

            id = entity.id,

            title = entity.title,

            author = entity.author,

            totalPages = entity.totalPages,

            currentPage = entity.currentPage,

            coverImage = entity.coverImage,

            fileType = entity.fileType,

            documentUri = entity.documentUri,

            lastReadingLocation = entity.lastReadingLocation,

            status = ReadingStatus.valueOf(entity.status),

            createdAt = entity.createdAt,

            updatedAt = entity.updatedAt

        )

    }

}
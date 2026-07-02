package com.enkay.bookjourney.feature.library.data.repository

import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.repository.BookRepository
import com.enkay.bookjourney.feature.library.data.dao.BookDao
import com.enkay.bookjourney.feature.library.data.mapper.BookMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor(

    private val dao: BookDao

) : BookRepository {

    override suspend fun addBook(
        book: Book
    ) {

        dao.insertBook(
            BookMapper.toEntity(book)
        )

    }

    override suspend fun updateBook(
        book: Book
    ) {

        dao.updateBook(
            BookMapper.toEntity(book)
        )

    }

    override suspend fun deleteBook(
        book: Book
    ) {

        dao.deleteBook(
            BookMapper.toEntity(book)
        )

    }

    override fun observeBook(
        id: Long
    ): Flow<Book?> {

        return dao.observeBook(id)
            .map { entity ->

                entity?.let(BookMapper::toDomain)

            }

    }

    override fun getAllBooks(): Flow<List<Book>> {

        return dao.getAllBooks()

            .map { list ->

                list.map(
                    BookMapper::toDomain
                )

            }

    }

    override suspend fun getTotalBooks(): Int =
        dao.getTotalBooks()

    override suspend fun getToReadBooks(): Int =
        dao.getToReadBooks()

    override suspend fun getReadingBooks(): Int =
        dao.getReadingBooks()

    override suspend fun getCompletedBooks(): Int =
        dao.getCompletedBooks()

    override suspend fun getDroppedBooks(): Int =
        dao.getDroppedBooks()

}
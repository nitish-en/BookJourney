package com.enkay.bookjourney.domain.repository

import com.enkay.bookjourney.domain.model.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {

    suspend fun addBook(
        book: Book
    )

    suspend fun updateBook(
        book: Book
    )

    suspend fun deleteBook(
        book: Book
    )

    fun observeBook(
        id: Long
    ): Flow<Book?>

    fun getAllBooks(): Flow<List<Book>>

}
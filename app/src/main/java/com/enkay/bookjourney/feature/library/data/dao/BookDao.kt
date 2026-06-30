package com.enkay.bookjourney.feature.library.data.dao

import androidx.room.*
import com.enkay.bookjourney.feature.library.data.entity.BookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {

    @Insert
    suspend fun insertBook(
        book: BookEntity
    )

    @Update
    suspend fun updateBook(
        book: BookEntity
    )

    @Delete
    suspend fun deleteBook(
        book: BookEntity
    )

    @Query(
        "SELECT * FROM books ORDER BY updatedAt DESC"
    )
    fun getAllBooks(): Flow<List<BookEntity>>

    @Query(
        "SELECT * FROM books WHERE id = :id"
    )
    suspend fun getBookById(
        id: Long
    ): BookEntity?

}
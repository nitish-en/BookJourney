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
    fun observeBook(
        id: Long
    ): Flow<BookEntity?>

    @Query("SELECT COUNT(*) FROM books")
    suspend fun getTotalBooks(): Int

    @Query("SELECT COUNT(*) FROM books WHERE status = 'TO_READ'")
    suspend fun getToReadBooks(): Int

    @Query("SELECT COUNT(*) FROM books WHERE status = 'READING'")
    suspend fun getReadingBooks(): Int

    @Query("SELECT COUNT(*) FROM books WHERE status = 'COMPLETED'")
    suspend fun getCompletedBooks(): Int

    @Query("SELECT COUNT(*) FROM books WHERE status = 'DROPPED'")
    suspend fun getDroppedBooks(): Int

}
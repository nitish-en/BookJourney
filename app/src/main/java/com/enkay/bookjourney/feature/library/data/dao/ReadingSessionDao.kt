package com.enkay.bookjourney.feature.library.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.enkay.bookjourney.feature.library.data.entity.ReadingSessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReadingSessionDao {

    @Insert

    suspend fun insertSession(

        session: ReadingSessionEntity

    )

    @Query(

        "SELECT * FROM reading_sessions WHERE bookId = :bookId ORDER BY createdAt DESC"

    )

    fun getSessionsForBook(

        bookId: Long

    ): Flow<List<ReadingSessionEntity>>

    @Query("SELECT COUNT(*) FROM reading_sessions")
    suspend fun getTotalReadingSessions(): Int

    @Query("SELECT IFNULL(SUM(pagesRead), 0) FROM reading_sessions")
    suspend fun getTotalPagesRead(): Int

}
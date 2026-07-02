package com.enkay.bookjourney.domain.model

data class LibraryStatistics(

    val totalBooks: Int = 0,

    val readingBooks: Int = 0,

    val completedBooks: Int = 0,

    val droppedBooks: Int = 0,

    val toReadBooks: Int = 0,

    val totalPagesRead: Int = 0,

    val totalReadingSessions: Int = 0

) {

    val completionProgress: Float
        get() =
            if (totalBooks == 0)
                0f
            else
                completedBooks.toFloat() / totalBooks

    val completionText: String
        get() =
            "$completedBooks of $totalBooks books completed"

    val averagePagesPerSession: Float
        get() =
            if (totalReadingSessions == 0)
                0f
            else
                totalPagesRead.toFloat() /
                        totalReadingSessions

}
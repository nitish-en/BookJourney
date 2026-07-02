package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.model.LibraryStatistics
import com.enkay.bookjourney.domain.repository.BookRepository
import com.enkay.bookjourney.domain.repository.ReadingSessionRepository
import javax.inject.Inject

class GetLibraryStatisticsUseCase @Inject constructor(

    private val bookRepository: BookRepository,

    private val readingSessionRepository: ReadingSessionRepository

) {

    suspend operator fun invoke(): LibraryStatistics {

        return LibraryStatistics(

            totalBooks =
                bookRepository.getTotalBooks(),

            readingBooks =
                bookRepository.getReadingBooks(),

            completedBooks =
                bookRepository.getCompletedBooks(),

            droppedBooks =
                bookRepository.getDroppedBooks(),

            toReadBooks =
                bookRepository.getToReadBooks(),

            totalPagesRead =
                readingSessionRepository.getTotalPagesRead(),

            totalReadingSessions =
                readingSessionRepository.getTotalReadingSessions()

        )

    }

}
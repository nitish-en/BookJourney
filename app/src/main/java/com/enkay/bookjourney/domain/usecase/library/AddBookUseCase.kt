package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.model.AddBook
import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.model.ReadingStatus
import com.enkay.bookjourney.domain.repository.BookRepository
import javax.inject.Inject

class AddBookUseCase @Inject constructor(

    private val repository: BookRepository

) {

    suspend operator fun invoke(
        addBook: AddBook
    ) {

        val currentTime = System.currentTimeMillis()

        repository.addBook(

            Book(

                title = addBook.title,

                author = addBook.author,

                totalPages = addBook.totalPages,

                currentPage = 0,

                coverImage = addBook.coverImage,

                fileType = addBook.fileType,

                documentUri = addBook.documentUri,

                lastReadingLocation = addBook.lastReadingLocation,

                status = ReadingStatus.TO_READ,

                createdAt = currentTime,

                updatedAt = currentTime

            )

        )

    }

}
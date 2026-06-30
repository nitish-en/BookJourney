package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.repository.BookRepository
import javax.inject.Inject

class UpdateBookUseCase @Inject constructor(
    private val repository: BookRepository
) {

    suspend operator fun invoke(book: Book) {
        repository.updateBook(book)
    }
}
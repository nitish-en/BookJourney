package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetBookUseCase @Inject constructor(

    private val repository: BookRepository

) {

    operator fun invoke(

        bookId: Long

    ): Flow<Book?> {

        return repository.observeBook(bookId)

    }

}
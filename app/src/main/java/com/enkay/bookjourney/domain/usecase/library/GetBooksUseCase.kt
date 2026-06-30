package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.repository.BookRepository
import javax.inject.Inject

class GetBooksUseCase @Inject constructor(

    private val repository: BookRepository

) {

    operator fun invoke() =
        repository.getAllBooks()

}
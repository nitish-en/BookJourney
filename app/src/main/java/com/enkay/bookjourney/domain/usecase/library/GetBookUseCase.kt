package com.enkay.bookjourney.domain.usecase.library

import com.enkay.bookjourney.domain.repository.BookRepository
import javax.inject.Inject

class GetBookUseCase @Inject constructor(

    private val repository: BookRepository

) {

    suspend operator fun invoke(
        id: Long
    ) = repository.getBookById(id)

}
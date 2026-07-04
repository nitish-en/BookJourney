package com.enkay.bookjourney.domain.usecase.library

data class LibraryUseCases(

    val addBook: AddBookUseCase,

    val updateBook: UpdateBookUseCase,

    val deleteBook: DeleteBookUseCase,

    val getBook: GetBookUseCase,

    val getBooks: GetBooksUseCase,

    val addReadingSession: AddReadingSessionUseCase,

    val getReadingSessions: GetReadingSessionsUseCase,

    val recordReadingSession: RecordReadingSessionUseCase,

    val getReadingHistory: GetReadingHistoryUseCase,

    val getLibraryStatistics: GetLibraryStatisticsUseCase,

    val importEpub: ImportEpubUseCase

)
package com.enkay.bookjourney.core.di

import com.enkay.bookjourney.domain.usecase.library.AddBookUseCase
import com.enkay.bookjourney.domain.usecase.library.AddReadingSessionUseCase
import com.enkay.bookjourney.domain.usecase.library.DeleteBookUseCase
import com.enkay.bookjourney.domain.usecase.library.GetBookUseCase
import com.enkay.bookjourney.domain.usecase.library.GetBooksUseCase
import com.enkay.bookjourney.domain.usecase.library.GetLibraryStatisticsUseCase
import com.enkay.bookjourney.domain.usecase.library.GetReadingHistoryUseCase
import com.enkay.bookjourney.domain.usecase.library.GetReadingSessionsUseCase
import com.enkay.bookjourney.domain.usecase.library.ImportEpubUseCase
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import com.enkay.bookjourney.domain.usecase.library.RecordReadingSessionUseCase
import com.enkay.bookjourney.domain.usecase.library.UpdateBookUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object LibraryModule {

    @Provides
    fun provideLibraryUseCases(

        addBookUseCase: AddBookUseCase,

        updateBookUseCase: UpdateBookUseCase,

        deleteBookUseCase: DeleteBookUseCase,

        getBookUseCase: GetBookUseCase,

        getBooksUseCase: GetBooksUseCase,

        addReadingSessionUseCase: AddReadingSessionUseCase,

        getReadingSessionsUseCase: GetReadingSessionsUseCase,

        recordReadingSessionUseCase: RecordReadingSessionUseCase,

        getReadingHistoryUseCase: GetReadingHistoryUseCase,

        getLibraryStatisticsUseCase: GetLibraryStatisticsUseCase,

        importEpubUseCase: ImportEpubUseCase

    ): LibraryUseCases {

        return LibraryUseCases(

            addBook = addBookUseCase,

            updateBook = updateBookUseCase,

            deleteBook = deleteBookUseCase,

            getBook = getBookUseCase,

            getBooks = getBooksUseCase,

            addReadingSession = addReadingSessionUseCase,

            getReadingSessions = getReadingSessionsUseCase,

            recordReadingSession = recordReadingSessionUseCase,

            getReadingHistory = getReadingHistoryUseCase,

            getLibraryStatistics = getLibraryStatisticsUseCase,

            importEpub = importEpubUseCase

        )

    }

}
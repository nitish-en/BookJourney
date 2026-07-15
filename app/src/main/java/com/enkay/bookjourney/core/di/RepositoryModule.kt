package com.enkay.bookjourney.core.di

import com.enkay.bookjourney.domain.repository.BookRepository
import com.enkay.bookjourney.domain.repository.ReaderRepository
import com.enkay.bookjourney.domain.repository.UserRepository
import com.enkay.bookjourney.feature.authentication.data.repository.UserRepositoryImpl
import com.enkay.bookjourney.feature.library.data.repository.BookRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.enkay.bookjourney.domain.repository.ReadingSessionRepository
import com.enkay.bookjourney.feature.library.data.repository.ReadingSessionRepositoryImpl
import com.enkay.bookjourney.feature.reader.repository.ReaderRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        repository: UserRepositoryImpl
    ): UserRepository

    @Binds
    @Singleton
    abstract fun bindBookRepository(
        repository: BookRepositoryImpl
    ): BookRepository

    @Binds
    @Singleton
    abstract fun bindReadingSessionRepository(

        repository: ReadingSessionRepositoryImpl

    ): ReadingSessionRepository

    @Binds
    abstract fun bindReaderRepository(
        impl: ReaderRepositoryImpl
    ): ReaderRepository

}
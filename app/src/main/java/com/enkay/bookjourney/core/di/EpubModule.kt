package com.enkay.bookjourney.core.di

import com.enkay.bookjourney.domain.repository.EpubMetadataExtractor
import com.enkay.bookjourney.feature.reader.data.parser.ReadiumEpubMetadataExtractor
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class EpubModule {

    @Binds
    @Singleton
    abstract fun bindEpubMetadataExtractor(
        implementation: ReadiumEpubMetadataExtractor
    ): EpubMetadataExtractor

}
package com.ahmad.raza.dailypulse.sources.di

import com.ahmad.raza.dailypulse.sources.data.SourcesDataSource
import com.ahmad.raza.dailypulse.sources.data.SourcesRepository
import com.ahmad.raza.dailypulse.sources.data.SourcesService
import com.ahmad.raza.dailypulse.sources.domain.SourcesUseCase
import com.ahmad.raza.dailypulse.sources.presentation.SourcesViewModel
import org.koin.dsl.module

val sourcesModule = module {
    single<SourcesService> { SourcesService(get()) }
    single<SourcesDataSource> { SourcesDataSource(getOrNull()) }
    single<SourcesRepository> { SourcesRepository(get(), get()) }
    single<SourcesUseCase> { SourcesUseCase(get()) }
    single<SourcesViewModel> { SourcesViewModel(get()) }
}
package com.ahmad.raza.dailypulse.articles.di

import com.ahmad.raza.dailypulse.articles.data.ArticlesDataSource
import com.ahmad.raza.dailypulse.articles.data.ArticlesRepository
import com.ahmad.raza.dailypulse.articles.data.ArticlesService
import com.ahmad.raza.dailypulse.articles.domain.ArticlesUseCase
import com.ahmad.raza.dailypulse.articles.presentation.ArticlesViewModel
import org.koin.dsl.module

val articlesModule = module {
    single<ArticlesService> { ArticlesService(get()) }
    single<ArticlesUseCase> { ArticlesUseCase(get()) }
    single<ArticlesViewModel> { ArticlesViewModel(get()) }
    single<ArticlesDataSource> { ArticlesDataSource(getOrNull()) }
    single<ArticlesRepository> { ArticlesRepository(get(), get()) }
}
package com.ahmad.raza.dailypulse.articles.di

import com.ahmad.raza.dailypulse.articles.ArticlesDataSource
import com.ahmad.raza.dailypulse.articles.ArticlesRepository
import com.ahmad.raza.dailypulse.articles.ArticlesService
import com.ahmad.raza.dailypulse.articles.ArticlesUseCase
import com.ahmad.raza.dailypulse.articles.ArticlesViewModel
import org.koin.dsl.module

val articlesModule = module {
    single<ArticlesService> { ArticlesService(get()) }
    single<ArticlesUseCase> { ArticlesUseCase(get()) }
    single<ArticlesViewModel> { ArticlesViewModel(get()) }
    single<ArticlesDataSource> { ArticlesDataSource(get()) }
    single<ArticlesRepository> { ArticlesRepository(get(), get()) }
}
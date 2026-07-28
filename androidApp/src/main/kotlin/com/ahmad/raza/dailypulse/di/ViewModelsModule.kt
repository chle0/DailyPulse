package com.ahmad.raza.dailypulse.di

import com.ahmad.raza.dailypulse.articles.presentation.ArticlesViewModel
import com.ahmad.raza.dailypulse.sources.presentation.SourcesViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelsModule = module {
    viewModel { ArticlesViewModel(get()) }
    viewModel { SourcesViewModel(get()) }
}
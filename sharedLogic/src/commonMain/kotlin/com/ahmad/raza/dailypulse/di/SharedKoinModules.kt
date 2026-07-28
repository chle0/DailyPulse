package com.ahmad.raza.dailypulse.di

import com.ahmad.raza.dailypulse.articles.di.articlesModule
import com.ahmad.raza.dailypulse.sources.di.sourcesModule

val sharedKoinModules = listOf(
    articlesModule,
    sourcesModule,
    networkModule
)
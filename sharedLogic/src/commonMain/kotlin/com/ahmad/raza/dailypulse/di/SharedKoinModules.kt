package com.ahmad.raza.dailypulse.di

import com.ahmad.raza.dailypulse.articles.di.articlesModule

val sharedKoinModules = listOf(
    articlesModule,
    networkModule
)
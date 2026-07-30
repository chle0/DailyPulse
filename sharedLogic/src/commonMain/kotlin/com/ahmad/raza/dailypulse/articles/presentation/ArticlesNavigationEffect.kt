package com.ahmad.raza.dailypulse.articles.presentation

sealed interface ArticlesNavigationEffect {
    data object OpenSources : ArticlesNavigationEffect
    data object OpenAboutDevice : ArticlesNavigationEffect
}
package com.ahmad.raza.dailypulse.articles.presentation

import com.ahmad.raza.dailypulse.articles.domain.NewsArticle

data class ArticlesState(
    val newsArticles: List<NewsArticle> = listOf(),
    val loading: Boolean = false,
    val isRefreshing: Boolean = false,
    val error: String? = null
)
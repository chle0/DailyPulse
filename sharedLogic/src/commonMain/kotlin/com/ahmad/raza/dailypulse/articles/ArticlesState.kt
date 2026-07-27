package com.ahmad.raza.dailypulse.articles

data class ArticlesState(
    val newsArticles: List<NewsArticle> = listOf(),
    val loading: Boolean = false,
    val isRefreshing: Boolean = false,
    val error: String? = null
)

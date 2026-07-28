package com.ahmad.raza.dailypulse.articles.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ArticlesResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<ArticleRaw>
)

@Serializable
data class ArticleRaw(
    val title: String,
    @SerialName("description")
    val desc: String? = null,
    @SerialName("urlToImage")
    val imageUrl: String? = null,
    @SerialName("publishedAt")
    val date: String
)



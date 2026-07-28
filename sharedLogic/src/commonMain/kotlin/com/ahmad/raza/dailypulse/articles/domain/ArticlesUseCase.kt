package com.ahmad.raza.dailypulse.articles.domain

import com.ahmad.raza.dailypulse.articles.data.ArticleRaw
import com.ahmad.raza.dailypulse.articles.data.ArticlesRepository
import kotlinx.datetime.TimeZone
import kotlinx.datetime.daysUntil
import kotlinx.datetime.toLocalDateTime
import kotlin.math.abs
import kotlin.time.Clock
import kotlin.time.Instant

class ArticlesUseCase(private val repository: ArticlesRepository) {
    suspend fun getArticles(forceFetch: Boolean): List<NewsArticle> {
        val articlesRaw = repository.getArticles(forceFetch)
        return mapArticles(articlesRaw)
    }

    private fun mapArticles(articleRaw: List<ArticleRaw>): List<NewsArticle> =
        articleRaw.map { raw ->
            NewsArticle(
                title = raw.title,
                desc = raw.desc ?: "Click to find out more.",
                imageUrl = raw.imageUrl
                    ?: "https://image.cnbcfm.com/api/v1/image/107326078-1698758530118-gettyimages-1765623456-wall26362_igj6ehhp.jpeg?v=1698758587&w=1920&h=1080",
                date = getDaysAgoString(raw.date)
            )
        }

    private fun getDaysAgoString(date: String): String {
        val today = Clock.System.now()
            .toLocalDateTime(TimeZone.currentSystemDefault())
            .date

        val articleDate = Instant.parse(date)
            .toLocalDateTime(TimeZone.currentSystemDefault())
            .date

        val days = today.daysUntil(articleDate)

        return when (abs(days)) {
            0 -> "Today"
            1 -> "Yesterday"
            else -> "${abs(days)} days ago"
        }
    }
}
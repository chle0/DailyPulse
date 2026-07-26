package com.ahmad.raza.dailypulse.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ahmad.raza.dailypulse.articles.Article

@Composable
fun ArticlesListView(
    articles: List<Article>
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(articles) { article ->
            ArticleItemView(article = article)

        }
    }

}
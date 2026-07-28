@file:Suppress("DEPRECATION")

package com.ahmad.raza.dailypulse.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.ahmad.raza.dailypulse.articles.presentation.ArticlesViewModel
import com.ahmad.raza.dailypulse.components.AppBar
import com.ahmad.raza.dailypulse.components.ArticlesListView
import com.ahmad.raza.dailypulse.components.ErrorMessage
import org.koin.androidx.compose.koinViewModel

@Composable
fun ArticlesScreen(
    onAboutButtonClick: () -> Unit,
    onSourcesButtonClick: () -> Unit
) {
    val articlesViewModel: ArticlesViewModel = koinViewModel()
    val articlesState = articlesViewModel.articlesState.collectAsState()

    Column {
        AppBar(onAboutButtonClick, onSourcesButtonClick)
        if (articlesState.value.newsArticles.isNotEmpty()) {
            ArticlesListView(articlesViewModel)
        }

        if (articlesState.value.error != null) {
            ErrorMessage(message = articlesState.value.error!!)
        }

    }
}
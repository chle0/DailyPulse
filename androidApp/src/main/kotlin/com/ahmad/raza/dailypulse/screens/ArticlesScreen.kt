@file:Suppress("DEPRECATION")

package com.ahmad.raza.dailypulse.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.ahmad.raza.dailypulse.articles.ArticlesViewModel
import com.ahmad.raza.dailypulse.components.AppBar
import com.ahmad.raza.dailypulse.components.ArticlesListView
import com.ahmad.raza.dailypulse.components.ErrorMessage
import com.ahmad.raza.dailypulse.components.Loader

@Composable
fun ArticlesScreen(
    onAboutButtonClick: () -> Unit,
    articlesViewModel: ArticlesViewModel
) {
    val articlesState = articlesViewModel.articlesState.collectAsState()

    Column {
        AppBar(onAboutButtonClick)
        if (articlesState.value.loading) {
            Loader()
        }
        if (articlesState.value.articles.isNotEmpty()) {
            ArticlesListView(articlesState.value.articles)
        }

        if (articlesState.value.error != null) {
            ErrorMessage(message = articlesState.value.error!!)
        }

    }
}
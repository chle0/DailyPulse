@file:Suppress("DEPRECATION")

package com.ahmad.raza.dailypulse.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import com.ahmad.raza.dailypulse.articles.presentation.ArticlesNavigationEffect
import com.ahmad.raza.dailypulse.articles.presentation.ArticlesViewModel
import com.ahmad.raza.dailypulse.components.AppBar
import com.ahmad.raza.dailypulse.components.ArticlesListView
import com.ahmad.raza.dailypulse.components.ErrorMessage
import com.ahmad.raza.dailypulse.navigation.AboutDevice
import com.ahmad.raza.dailypulse.navigation.Navigator
import com.ahmad.raza.dailypulse.navigation.Sources
import org.koin.compose.koinInject

@Composable
fun ArticlesScreen(
    navigator: Navigator
) {
    val articlesViewModel: ArticlesViewModel = koinInject()
    val articlesState = articlesViewModel.articlesState.collectAsState()

    LaunchedEffect(Unit) {
        articlesViewModel.navigation.collect { event ->
            when (event) {
                ArticlesNavigationEffect.OpenAboutDevice ->
                    navigator.navigate(AboutDevice)

                ArticlesNavigationEffect.OpenSources ->
                    navigator.navigate(Sources)
            }
        }
    }
    Column {
        AppBar(
            onAboutButtonClick = articlesViewModel::onAboutClicked,
            onSourcesButtonClick = articlesViewModel::onSourcesClicked
        )
        if (articlesState.value.newsArticles.isNotEmpty()) {
            ArticlesListView(articlesViewModel)
        }

        if (articlesState.value.error != null) {
            ErrorMessage(message = articlesState.value.error!!)
        }

    }
}
package com.ahmad.raza.dailypulse.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.ahmad.raza.dailypulse.articles.presentation.ArticlesViewModel
import com.ahmad.raza.dailypulse.sources.presentation.SourcesViewModel

@Composable
fun ArticlesListView(
    viewModel: ArticlesViewModel
) {

    val state by viewModel.articlesState.collectAsState()

    PullToRefreshBox(
        isRefreshing = state.isRefreshing, onRefresh = {
            viewModel.refresh()
        }) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(state.newsArticles) { article ->
                ArticleItemView(article)
            }
        }
    }


}

@Composable
fun SourcesListView(viewModel: SourcesViewModel) {
    val sourceState by viewModel.sourcesState.collectAsState()

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(sourceState.sources) { source ->
            SourceItemView(source = source)
        }
    }

}
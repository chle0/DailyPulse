package com.ahmad.raza.dailypulse.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.ahmad.raza.dailypulse.components.ErrorMessage
import com.ahmad.raza.dailypulse.components.SourcesListView
import com.ahmad.raza.dailypulse.components.Toolbar
import com.ahmad.raza.dailypulse.sources.presentation.SourcesViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun SourcesScreen(
    onBackButtonClick: () -> Unit
) {
    val sourcesViewModel: SourcesViewModel = koinViewModel()
    val sourcesState = sourcesViewModel.sourcesState.collectAsState()

    Column {
        Toolbar(title = "Sources", onBackButtonClick = onBackButtonClick)
        if (sourcesState.value.sources.isNotEmpty()) {
            SourcesListView(sourcesViewModel)
        }

        if (sourcesState.value.error != null) {
            ErrorMessage(message = sourcesState.value.error!!)
        }

    }
}
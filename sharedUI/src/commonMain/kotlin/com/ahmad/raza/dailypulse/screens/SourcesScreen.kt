package com.ahmad.raza.dailypulse.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.ahmad.raza.dailypulse.components.ErrorMessage
import com.ahmad.raza.dailypulse.components.SourcesListView
import com.ahmad.raza.dailypulse.components.Toolbar
import com.ahmad.raza.dailypulse.navigation.Navigator
import com.ahmad.raza.dailypulse.sources.presentation.SourcesViewModel
import org.koin.compose.koinInject

@Composable
fun SourcesScreen(
    navigator: Navigator
) {
    val sourcesViewModel: SourcesViewModel = koinInject()
    val sourcesState = sourcesViewModel.sourcesState.collectAsState()

    Column {
        Toolbar(
            title = "Sources",
            onBackButtonClick = navigator::back
        )
        if (sourcesState.value.sources.isNotEmpty()) {
            SourcesListView(sourcesViewModel)
        }

        if (sourcesState.value.error != null) {
            ErrorMessage(message = sourcesState.value.error!!)
        }

    }
}
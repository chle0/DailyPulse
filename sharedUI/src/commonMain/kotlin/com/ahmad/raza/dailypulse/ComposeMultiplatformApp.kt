package com.ahmad.raza.dailypulse

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ahmad.raza.dailypulse.navigation.AppNavigation
import com.ahmad.raza.dailypulse.theme.DailyPulseTheme

@Suppress("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ComposeMultiplatformApp() {
    DailyPulseTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            AppNavigation()
        }
    }
}
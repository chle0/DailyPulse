package com.ahmad.raza.dailypulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ahmad.raza.dailypulse.articles.ArticlesViewModel
import com.ahmad.raza.dailypulse.navigation.AppNavigation
import com.ahmad.raza.dailypulse.screens.AboutDeviceScreen
import com.ahmad.raza.dailypulse.screens.ArticlesScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val articlesViewModel: ArticlesViewModel by viewModels()
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        Platform().logSystemInfo()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(articlesViewModel = articlesViewModel)
                }
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    AboutDeviceScreen(onBackButtonClick = {})
}
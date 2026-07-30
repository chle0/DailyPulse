package com.ahmad.raza.dailypulse.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.ahmad.raza.dailypulse.screens.AboutDeviceScreen
import com.ahmad.raza.dailypulse.screens.ArticlesScreen
import com.ahmad.raza.dailypulse.screens.SourcesScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val navigator = remember(navController) {
        NavigatorImpl(navController)
    }

    NavHost(
        navController = navController, startDestination = Articles
    ) {
        animatedComposable<Articles> {
            ArticlesScreen(navigator)
        }

        animatedComposable<Sources> {
            SourcesScreen(navigator)
        }

        animatedComposable<AboutDevice> {
            AboutDeviceScreen(navigator)
        }
    }
}
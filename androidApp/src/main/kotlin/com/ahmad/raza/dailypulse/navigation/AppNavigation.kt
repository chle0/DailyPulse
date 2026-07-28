package com.ahmad.raza.dailypulse.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ahmad.raza.dailypulse.screens.AboutDeviceScreen
import com.ahmad.raza.dailypulse.screens.ArticlesScreen
import com.ahmad.raza.dailypulse.screens.SourcesScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold {
        AppNavHost(
            navController = navController, modifier = Modifier
                .fillMaxSize()
                .padding(it)
        )
    }
}

@Composable
fun AppNavHost(
    navController: NavHostController, modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController, startDestination = Screen.ARTICLES.route, modifier = modifier
    ) {
        composable(Screen.ARTICLES.route) {
            ArticlesScreen(onAboutButtonClick = {
                navController.navigate(Screen.ABOUT_DEVICE.route)
            }, onSourcesButtonClick = { navController.navigate(Screen.SOURCES.route) })
        }

        composable(Screen.SOURCES.route) {
            SourcesScreen(
                onBackButtonClick = { navController.popBackStack() })
        }

        composable(Screen.ABOUT_DEVICE.route) {
            AboutDeviceScreen(
                onBackButtonClick = { navController.popBackStack() })
        }
    }
}
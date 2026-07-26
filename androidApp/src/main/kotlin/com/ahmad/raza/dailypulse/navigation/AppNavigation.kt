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
import com.ahmad.raza.dailypulse.articles.ArticlesViewModel
import com.ahmad.raza.dailypulse.screens.AboutDeviceScreen
import com.ahmad.raza.dailypulse.screens.ArticlesScreen

@Composable
fun AppNavigation(articlesViewModel: ArticlesViewModel) {
    val navController = rememberNavController()

    Scaffold {
        AppNavHost(
            navController = navController,
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            articlesViewModel
        )
    }
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    articlesViewModel: ArticlesViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ARTICLES.route,
        modifier = modifier
    ) {
        composable(Screen.ARTICLES.route) {
            ArticlesScreen(
                onAboutButtonClick = {
                    navController.navigate(Screen.ABOUT_DEVICE.route)
                },
                articlesViewModel = articlesViewModel
            )
        }
        composable(Screen.ABOUT_DEVICE.route) {
            AboutDeviceScreen(
                onBackButtonClick = { navController.popBackStack() }
            )
        }
    }
}
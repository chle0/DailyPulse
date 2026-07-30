package com.ahmad.raza.dailypulse.navigation

import androidx.navigation.NavHostController

class NavigatorImpl(
    private val navHostController: NavHostController
) : Navigator {
    override fun navigate(destination: Any) {
        navHostController.navigate(destination)
    }

    override fun back() {
        navHostController.popBackStack()
    }

    override fun popToRoot() {
        navHostController.popBackStack(
            route = Articles,
            inclusive = false
        )
    }

    override fun replace(destination: Any) {
        navHostController.navigate(destination) {
            popUpTo(navHostController.graph.startDestinationId)
        }
    }

}
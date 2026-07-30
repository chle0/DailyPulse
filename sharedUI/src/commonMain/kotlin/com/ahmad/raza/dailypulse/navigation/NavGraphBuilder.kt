package com.ahmad.raza.dailypulse.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

inline fun <reified T : Any> NavGraphBuilder.animatedComposable(
    noinline content: @Composable () -> Unit
) {
    composable<T>(
        enterTransition = { NavigationTransitions.enter(this) },
        exitTransition = { NavigationTransitions.exit(this) },
        popEnterTransition = { NavigationTransitions.popEnter(this) },
        popExitTransition = { NavigationTransitions.popExit(this) }
    ) {
        content()
    }
}
package com.ahmad.raza.dailypulse.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut

object NavigationTransitions {

    fun enter(scope: AnimatedContentTransitionScope<*>): EnterTransition =
        with(scope) {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(250)
            ) + fadeIn(tween(250))
        }

    fun exit(scope: AnimatedContentTransitionScope<*>): ExitTransition =
        with(scope) {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(250)
            ) + fadeOut(tween(250))
        }

    fun popEnter(scope: AnimatedContentTransitionScope<*>): EnterTransition =
        with(scope) {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(250)
            ) + fadeIn(tween(250))
        }

    fun popExit(scope: AnimatedContentTransitionScope<*>): ExitTransition =
        with(scope) {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(250)
            ) + fadeOut(tween(250))
        }
}
package com.ahmad.raza.dailypulse.navigation

interface Navigator {
    fun navigate(destination: Any)
    fun back()
    fun popToRoot()
    fun replace(destination: Any)
}
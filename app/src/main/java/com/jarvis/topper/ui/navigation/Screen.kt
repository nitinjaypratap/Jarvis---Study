package com.jarvis.topper.ui.navigation

sealed class Screen(val route: String) {
    data object Boot : Screen("boot")
    data object Welcome : Screen("welcome")
    data object Registration : Screen("registration")
    data object Main : Screen("main")
    data object Home : Screen("home")
    data object Missions : Screen("missions")
    data object Universe : Screen("universe")
    data object JarvisChat : Screen("jarvis")
    data object HeroProfile : Screen("hero")
    data object Settings : Screen("settings")
    data object Privacy : Screen("privacy")
}

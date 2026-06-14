package com.hydrationcompanion.ui.navigation

sealed class Screen(val route: String) {
    object Onboarding    : Screen("onboarding")
    object Home          : Screen("home")
    object Stats         : Screen("stats")
    object Settings      : Screen("settings")
    object Timeline      : Screen("timeline")
    object BottleManager : Screen("bottles")
}

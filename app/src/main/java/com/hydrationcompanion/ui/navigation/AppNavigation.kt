package com.hydrationcompanion.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hydrationcompanion.ui.bottles.BottleManagerScreen
import com.hydrationcompanion.ui.home.HomeScreen
import com.hydrationcompanion.ui.onboarding.OnboardingScreen
import com.hydrationcompanion.ui.onboarding.OnboardingViewModel
import com.hydrationcompanion.ui.settings.SettingsScreen
import com.hydrationcompanion.ui.stats.StatsScreen
import com.hydrationcompanion.ui.timeline.TimelineScreen

@Composable
fun AppNavigation(startDestination: String) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {

        composable(Screen.Onboarding.route) {
            val vm: OnboardingViewModel = hiltViewModel()
            OnboardingScreen(
                viewModel = vm,
                onComplete = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToStats = { navController.navigate(Screen.Stats.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                onNavigateToTimeline = { navController.navigate(Screen.Timeline.route) },
                onNavigateToBottles = { navController.navigate(Screen.BottleManager.route) }
            )
        }

        composable(Screen.Stats.route) {
            StatsScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onNavigateToBottles = { navController.navigate(Screen.BottleManager.route) }
            )
        }

        composable(Screen.Timeline.route) {
            TimelineScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.BottleManager.route) {
            BottleManagerScreen(onBack = { navController.popBackStack() })
        }
    }
}

package com.hydrationcompanion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.service.WorkerScheduler
import com.hydrationcompanion.ui.navigation.AppNavigation
import com.hydrationcompanion.ui.navigation.Screen
import com.hydrationcompanion.ui.theme.HydrationTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var settingsRepository: SettingsRepository
    @Inject lateinit var workerScheduler: WorkerScheduler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val startDestination = runBlocking {
            val settings = settingsRepository.getSettings()
            if (settings.onboardingComplete) {
                // Ensure all workers are registered on every launch (safe with KEEP policy)
                workerScheduler.schedule()
                Screen.Home.route
            } else {
                Screen.Onboarding.route
            }
        }

        setContent {
            HydrationTheme {
                AppNavigation(startDestination = startDestination)
            }
        }
    }
}

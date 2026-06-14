package com.hydrationcompanion.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.data.repository.WaterRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class ScreenUnlockReceiver : BroadcastReceiver() {

    companion object {
        private const val TAG = "ScreenUnlockReceiver"
        // Set to false before release — skips the time gate during testing
        private const val TEST_MODE = true
    }

    @Inject lateinit var settingsRepository: SettingsRepository
    @Inject lateinit var waterRepository: WaterRepository
    @Inject lateinit var notificationHelper: NotificationHelper

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_USER_PRESENT) return
        Log.d(TAG, "USER_PRESENT received")

        val pending = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                checkAndNotify(context)
            } finally {
                pending.finish()
            }
        }
    }

    private suspend fun checkAndNotify(context: Context) {
        if (!UsageStatsHelper.hasUsageAccessPermission(context)) {
            Log.d(TAG, "Usage Access not granted — skipping")
            return
        }

        val settings = settingsRepository.getSettings()
        val recentApp = UsageStatsHelper.getMostRecentTriggerApp(context, settings.enabledAppSet(), 30 * 60_000L)
        Log.d(TAG, "Recent trigger app: $recentApp | trigger set: ${settings.enabledAppSet()}")

        if (recentApp == null) {
            Log.d(TAG, "Not a trigger app — skipping")
            return
        }

        val lastEntry = waterRepository.getLastEntry()
        val minutesAgo = if (lastEntry != null)
            (System.currentTimeMillis() - lastEntry.timestamp) / 60_000L else 999L

        // In production: only notify if last drink exceeds the threshold (default 2 hours)
        if (!TEST_MODE && minutesAgo < settings.reminderThresholdMinutes) {
            Log.d(TAG, "Last drink ${minutesAgo}m ago — within threshold, skipping")
            return
        }

        Log.d(TAG, "Firing trigger notification (${minutesAgo}m since last drink)")
        notificationHelper.showTriggerAppReminder(
            lastDrinkMinutesAgo = minutesAgo,
            sound = settings.notificationSound,
            vibration = settings.notificationVibration
        )
    }
}

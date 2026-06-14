package com.hydrationcompanion.service

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.data.repository.WaterRepository
import com.hydrationcompanion.domain.HydrationEngine
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class TriggerAppWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository,
    private val notificationHelper: NotificationHelper,
    private val hydrationEngine: HydrationEngine
) : CoroutineWorker(context, params) {

    companion object {
        private const val TAG = "TriggerAppWorker"
    }

    override suspend fun doWork(): Result {
        if (!UsageStatsHelper.hasUsageAccessPermission(applicationContext)) {
            Log.d(TAG, "No usage access — skip")
            return Result.success()
        }

        val settings = settingsRepository.getSettings()
        if (settings.enabledAppSet().isEmpty()) {
            Log.d(TAG, "No trigger apps configured — skip")
            return Result.success()
        }

        val triggerApps = settings.enabledAppSet()
        val recentTriggerApp = UsageStatsHelper.getMostRecentTriggerApp(applicationContext, triggerApps, 15 * 60_000L)
        Log.d(TAG, "Recent trigger app: $recentTriggerApp | trigger set: $triggerApps")
        if (recentTriggerApp == null) {
            Log.d(TAG, "No trigger app used in last 15 min — skip")
            return Result.success()
        }

        val lastEntry = waterRepository.getLastEntry()
        val minutesAgo = if (lastEntry != null)
            (System.currentTimeMillis() - lastEntry.timestamp) / 60_000L else 999L
        Log.d(TAG, "Minutes since last drink: $minutesAgo, threshold: ${settings.reminderThresholdMinutes}")

        if (minutesAgo < settings.reminderThresholdMinutes) {
            Log.d(TAG, "Within threshold — skip")
            return Result.success()
        }

        if (hydrationEngine.isCooldownActive()) {
            Log.d(TAG, "Cooldown active — skip")
            return Result.success()
        }

        Log.d(TAG, "All gates passed — firing notification")
        notificationHelper.showTriggerAppReminder(
            lastDrinkMinutesAgo = minutesAgo,
            sound = settings.notificationSound,
            vibration = settings.notificationVibration
        )
        settingsRepository.recordReminderShown()

        return Result.success()
    }
}

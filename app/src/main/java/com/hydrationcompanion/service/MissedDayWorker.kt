package com.hydrationcompanion.service

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.data.repository.WaterRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.util.Calendar

/**
 * Runs once a day (scheduled by [WorkerScheduler]).
 * Sends a gentle one-off reminder when the user has logged nothing for a full day.
 * Limited to one notification per day — never spams.
 */
@HiltWorker
class MissedDayWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository,
    private val notificationHelper: NotificationHelper
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        // Only fire if screen is on and DND is not active
        if (DeviceStateHelper.isScreenOff(applicationContext)) return Result.success()
        if (DeviceStateHelper.isDndActive(applicationContext)) return Result.success()

        val yesterdayTotal = waterRepository.getDailyTotals(2).firstOrNull()?.second ?: 0
        if (yesterdayTotal > 0) return Result.success()  // user drank yesterday, no action needed

        val todayTotal = waterRepository.getDailyTotals(1).firstOrNull()?.second ?: 0
        if (todayTotal > 0) return Result.success()      // user already drank today, no need to nudge

        val settings = settingsRepository.getSettings()

        // Send a low-priority missed-day nudge
        notificationHelper.showHydrationReminder(
            lastDrinkMinutesAgo = 1440L, // 24 h
            motivationalMessage = "It looks like you missed your hydration goal yesterday. A fresh start today! 💧",
            sound = false,
            vibration = false
        )

        return Result.success()
    }
}

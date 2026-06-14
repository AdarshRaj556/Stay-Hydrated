package com.hydrationcompanion.service

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.data.repository.WaterRepository
import com.hydrationcompanion.domain.HydrationEngine
import com.hydrationcompanion.domain.PatternAnalyzer
import com.hydrationcompanion.domain.ReminderScorer
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.util.Calendar

/**
 * Runs every 15 minutes (or at the user-configured frequency).
 * Applies all gate checks before showing a reminder notification.
 */
@HiltWorker
class HydrationCheckWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val hydrationEngine: HydrationEngine,
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository,
    private val notificationHelper: NotificationHelper,
    private val reminderScorer: ReminderScorer,
    private val patternAnalyzer: PatternAnalyzer
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val settings = settingsRepository.getSettings()

        // ── Gate 1: Device conditions ──────────────────────────────────────
        if (DeviceStateHelper.shouldSkipReminder(applicationContext)) return Result.success()

        // ── Gate 2: Quiet hours ────────────────────────────────────────────
        if (hydrationEngine.isQuietHours(settings)) return Result.success()

        // ── Gate 3: Weekend schedule ───────────────────────────────────────
        if (hydrationEngine.isWeekendAndShouldSkip(settings)) return Result.success()

        // ── Gate 4: Hydration need ─────────────────────────────────────────
        if (!hydrationEngine.isHydrationNeeded()) return Result.success()

        // ── Gate 5: Cooldown and daily cap ────────────────────────────────
        if (hydrationEngine.isCooldownActive()) return Result.success()
        if (hydrationEngine.hasExceededDailyReminderLimit()) return Result.success()

        // ── Gate 6: Trigger app in foreground ─────────────────────────────
        val recentApp = UsageStatsHelper.getMostRecentTriggerApp(applicationContext, settings.enabledAppSet())
            ?: return Result.success()

        // ── Gate 7: Reminder score ─────────────────────────────────────────
        val lastEntry = waterRepository.getLastEntry()
        val minutesAgo = if (lastEntry != null)
            (System.currentTimeMillis() - lastEntry.timestamp) / 60_000
        else 9999L

        val dailyTotals = waterRepository.getDailyTotals(1)
        val todayMl = dailyTotals.lastOrNull()?.second ?: 0
        val streaks = hydrationEngine.computeStreaks(settings.dailyGoalMl)

        val ctx = ReminderScorer.ReminderContext(
            minutesSinceLastDrink = minutesAgo,
            thresholdMinutes = settings.reminderThresholdMinutes,
            goalMl = settings.dailyGoalMl,
            todayTotalMl = todayMl,
            streakDays = streaks.first,
            scoreThreshold = settings.reminderScoreThreshold
        )
        if (!reminderScorer.shouldShow(ctx)) return Result.success()

        // ── All gates passed — show notification ──────────────────────────
        val remaining = (settings.dailyGoalMl - todayMl).coerceAtLeast(0)
        val title = hydrationEngine.buildNotificationTitle(streaks.first, todayMl, settings.dailyGoalMl)
        val body = hydrationEngine.buildNotificationBody(
            minutesSinceLastDrink = minutesAgo,
            remainingMl = remaining,
            streakDays = streaks.first,
            triggerAppPackage = recentApp,
            todayMl = todayMl,
            goalMl = settings.dailyGoalMl
        )

        notificationHelper.showHydrationReminder(
            lastDrinkMinutesAgo = minutesAgo,
            motivationalMessage = body,
            sound = settings.notificationSound,
            vibration = settings.notificationVibration
        )
        settingsRepository.recordReminderShown()

        // Refresh patterns every time a reminder fires
        patternAnalyzer.refresh()

        return Result.success()
    }
}

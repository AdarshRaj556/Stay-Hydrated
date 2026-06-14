package com.hydrationcompanion.domain

import com.hydrationcompanion.data.entity.AppSettings
import com.hydrationcompanion.data.repository.PatternRepository
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.data.repository.WaterRepository
import com.hydrationcompanion.domain.model.RecoveryState
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Central business logic for hydration decisions.
 * All methods are suspend functions safe to call from coroutines or Workers.
 */
@Singleton
class HydrationEngine @Inject constructor(
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository,
    private val patternRepository: PatternRepository
) {

    // ── Gate checks ───────────────────────────────────────────────────────────

    suspend fun isHydrationNeeded(): Boolean {
        val settings = settingsRepository.getSettings()
        val last = waterRepository.getLastEntry() ?: return true
        val elapsed = (System.currentTimeMillis() - last.timestamp) / 60_000
        return elapsed >= settings.reminderThresholdMinutes
    }

    suspend fun isCooldownActive(): Boolean {
        val settings = settingsRepository.getSettings()
        val last = settingsRepository.getLastReminder() ?: return false
        val elapsed = (System.currentTimeMillis() - last.timestamp) / 60_000
        val cooldown = if (last.actionTaken == "IGNORE") settings.ignoreCooldownMinutes
                       else settings.cooldownMinutes
        return elapsed < cooldown
    }

    suspend fun hasExceededDailyReminderLimit(): Boolean {
        val settings = settingsRepository.getSettings()
        val count = settingsRepository.countRemindersShownToday(startOfToday())
        return count >= settings.maxRemindersPerDay
    }

    fun isQuietHours(settings: AppSettings): Boolean {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return settings.isQuietHour(hour)
    }

    fun isWeekendAndShouldSkip(settings: AppSettings): Boolean {
        if (settings.weekendRemindersEnabled) return false
        val day = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
        return day == Calendar.SATURDAY || day == Calendar.SUNDAY
    }

    // ── Recovery ─────────────────────────────────────────────────────────────

    /**
     * Computes how far behind the user is relative to a linear drinking pace
     * spread across a 7 AM–11 PM window.
     */
    fun computeRecoveryState(todayMl: Int, goalMl: Int): RecoveryState {
        val cal = Calendar.getInstance()
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        val minute = cal.get(Calendar.MINUTE)

        val windowStart = 7
        val windowEnd = 23
        val windowMinutes = (windowEnd - windowStart) * 60

        val elapsedMinutes = ((hour - windowStart) * 60 + minute).coerceAtLeast(0)
        val fraction = (elapsedMinutes.toFloat() / windowMinutes).coerceIn(0f, 1f)
        val expected = (goalMl * fraction).toInt()
        val deficit = (expected - todayMl).coerceAtLeast(0)

        val suggested = when {
            deficit > 600 -> 500
            deficit > 350 -> 250
            deficit > 0   -> 150
            else          -> 0
        }
        return RecoveryState(
            expectedByNowMl = expected,
            actualMl = todayMl,
            deficitMl = deficit,
            suggestedNextMl = suggested
        )
    }

    // ── Streaks ───────────────────────────────────────────────────────────────

    suspend fun computeStreaks(goalMl: Int): Pair<Int, Int> {
        val days = waterRepository.getDailyTotals(90)
        var currentStreak = 0
        var longestStreak = 0
        var tempStreak = 0

        for ((index, pair) in days.reversed().withIndex()) {
            if (pair.second >= goalMl) {
                tempStreak++
                if (index == 0) currentStreak = tempStreak
                if (tempStreak > longestStreak) longestStreak = tempStreak
            } else {
                if (index == 0) currentStreak = 0
                if (tempStreak > longestStreak) longestStreak = tempStreak
                tempStreak = 0
            }
        }
        return Pair(currentStreak, longestStreak)
    }

    // ── Smart notification content ─────────────────────────────────────────

    /**
     * Generates a contextual motivational message for the notification body.
     * Prioritises the most salient signal in this order:
     * goal-almost-reached → streak → recovery deficit → pattern match → fallback.
     */
    suspend fun buildNotificationBody(
        minutesSinceLastDrink: Long,
        remainingMl: Int,
        streakDays: Int,
        triggerAppPackage: String?,
        todayMl: Int,
        goalMl: Int
    ): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val pattern = patternRepository.getByHour(hour)

        val recovery = computeRecoveryState(todayMl, goalMl)

        val timeStr = formatMinutes(minutesSinceLastDrink)

        return when {
            remainingMl in 1..400 ->
                "Only ${remainingMl}ml away from today's goal! You've got this 🎯"
            todayMl >= goalMl ->
                "Daily goal smashed! Amazing work 🎉"
            streakDays >= 7 ->
                "Hydration streak: $streakDays days 🔥 Keep it going!"
            recovery.isSignificantlyBehind ->
                "You're ${recovery.deficitMl}ml behind today's pace. Try ${recovery.suggestedNextMl}ml now."
            pattern?.isTypicalDrinkingHour == true ->
                "You usually drink water around this time — don't break the pattern 💧"
            triggerAppPackage != null ->
                "You've been on ${appFriendlyName(triggerAppPackage)} for a while. Time for a sip?"
            streakDays in 2..6 ->
                "Hydration streak: $streakDays days 🔥"
            else ->
                FALLBACK_MESSAGES.random()
        } + "\n\nLast drink: $timeStr ago"
    }

    fun buildNotificationTitle(streakDays: Int, todayMl: Int, goalMl: Int): String = when {
        todayMl >= goalMl -> "Goal reached today! 🎉"
        streakDays >= 5   -> "Day $streakDays streak — keep it up! 💧"
        else              -> "Hydration Check 💧"
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private fun startOfToday(): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0);      cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    private fun formatMinutes(minutes: Long): String {
        val h = minutes / 60; val m = minutes % 60
        return if (h > 0) "${h}h ${m}m" else "${m}m"
    }

    private fun appFriendlyName(pkg: String): String = when (pkg) {
        "com.instagram.android"     -> "Instagram"
        "com.whatsapp"              -> "WhatsApp"
        "com.google.android.youtube"-> "YouTube"
        "org.telegram.messenger"    -> "Telegram"
        "com.snapchat.android"      -> "Snapchat"
        "com.android.chrome"        -> "Chrome"
        else                        -> "that app"
    }

    companion object {
        private val FALLBACK_MESSAGES = listOf(
            "One glass before the next reel 💧",
            "Quick sip between scrolls 🌊",
            "Small sips, big difference 💙",
            "Hydration = focus + energy ⚡",
            "Your body asked for water. Your apps can wait.",
            "Drink water. Scroll guilt-free. 😌",
            "Even 100ml counts right now!"
        )

        /** Legacy companion accessor used by older call sites. */
        fun getMotivationalMessage(streakDays: Int, remainingMl: Int): String = when {
            streakDays >= 5        -> "Hydration streak: $streakDays days 🔥"
            remainingMl in 1..600  -> "You are ${remainingMl}ml away from today's goal."
            else                   -> FALLBACK_MESSAGES.random()
        }
    }
}

package com.hydrationcompanion.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Singleton settings row (id always = 1).
 * New columns added in database version 2.
 */
@Entity(tableName = "app_settings")
data class AppSettings(
    @PrimaryKey val id: Int = 1,
    // ── Core hydration ──────────────────────────────────────────────────
    val dailyGoalMl: Int = 2500,
    val reminderThresholdMinutes: Int = 120,
    val cooldownMinutes: Int = 45,
    val ignoreCooldownMinutes: Int = 60,
    val maxRemindersPerDay: Int = 6,
    val defaultLogAmountMl: Int = 250,
    // ── Trigger apps ────────────────────────────────────────────────────
    val enabledTriggerApps: String = DEFAULT_TRIGGER_APPS,
    // ── Notification ────────────────────────────────────────────────────
    val notificationSound: Boolean = false,
    val notificationVibration: Boolean = false,
    // ── Quiet hours (v2) ────────────────────────────────────────────────
    val quietHoursEnabled: Boolean = false,
    val quietHoursStart: Int = 23,   // 11 PM
    val quietHoursEnd: Int = 8,      // 8 AM
    // ── Schedule (v2) ───────────────────────────────────────────────────
    val weekendRemindersEnabled: Boolean = true,
    val reminderFrequencyMinutes: Int = 15,
    // ── Bottles (v2) ────────────────────────────────────────────────────
    val activeBottleId: Long = -1L,
    // ── Meta ────────────────────────────────────────────────────────────
    val onboardingComplete: Boolean = false,
    val reminderScoreThreshold: Int = 45
) {
    companion object {
        const val DEFAULT_TRIGGER_APPS =
            "com.instagram.android,com.whatsapp,com.google.android.youtube," +
            "org.telegram.messenger,com.snapchat.android,com.android.chrome"
    }

    fun enabledAppSet(): Set<String> =
        if (enabledTriggerApps.isBlank()) emptySet()
        else enabledTriggerApps.split(",").map { it.trim() }.filter { it.isNotEmpty() }.toSet()

    /** Returns true if the given wall-clock hour falls inside the quiet window. */
    fun isQuietHour(hour: Int): Boolean {
        if (!quietHoursEnabled) return false
        return if (quietHoursStart > quietHoursEnd) {
            // Crosses midnight, e.g. 23 → 8
            hour >= quietHoursStart || hour < quietHoursEnd
        } else {
            hour in quietHoursStart until quietHoursEnd
        }
    }
}

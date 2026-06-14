package com.hydrationcompanion.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Per-hour drinking and reminder-response statistics.
 * One row per hour of the day (0–23), updated by PatternAnalyzer.
 */
@Entity(
    tableName = "hydration_patterns",
    indices = [Index(value = ["hourOfDay"], unique = true)]
)
data class HydrationPattern(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val hourOfDay: Int,
    val avgIntakeMl: Float = 0f,
    val drinkCount: Int = 0,
    val reminderShownCount: Int = 0,
    val reminderAcceptedCount: Int = 0,
    val lastUpdated: Long = System.currentTimeMillis()
) {
    /** 0–1 acceptance rate; defaults to 1 when no history yet (benefit of the doubt). */
    val responseRate: Float
        get() = if (reminderShownCount > 0) {
            reminderAcceptedCount.toFloat() / reminderShownCount
        } else {
            1f
        }

    val isTypicalDrinkingHour: Boolean
        get() = avgIntakeMl > 50f && drinkCount >= 3
}

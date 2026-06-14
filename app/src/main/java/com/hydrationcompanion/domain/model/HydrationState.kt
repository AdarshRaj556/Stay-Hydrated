package com.hydrationcompanion.domain.model

data class HydrationState(
    val todayTotalMl: Int = 0,
    val dailyGoalMl: Int = 2500,
    val lastDrinkTimestamp: Long? = null,
    val currentStreakDays: Int = 0,
    val longestStreakDays: Int = 0
) {
    val progressFraction: Float
        get() = (todayTotalMl.toFloat() / dailyGoalMl).coerceIn(0f, 1f)

    val remainingMl: Int
        get() = (dailyGoalMl - todayTotalMl).coerceAtLeast(0)

    val minutesSinceLastDrink: Long?
        get() = lastDrinkTimestamp?.let {
            (System.currentTimeMillis() - it) / 60_000
        }

    val isGoalReached: Boolean
        get() = todayTotalMl >= dailyGoalMl
}

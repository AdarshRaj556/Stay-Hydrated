package com.hydrationcompanion.domain

import com.hydrationcompanion.data.repository.PatternRepository
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Produces a 0–100 relevance score for a potential reminder.
 * A reminder is only shown when the score meets [scoreThreshold].
 *
 * Score breakdown:
 *  - Time since last drink   0–35 pts
 *  - Goal deficit urgency    0–20 pts
 *  - Pattern match (hour)    0–25 pts
 *  - Historical response rate 0–15 pts
 *  - Streak momentum          0–5 pts
 */
@Singleton
class ReminderScorer @Inject constructor(
    private val patternRepository: PatternRepository
) {

    data class ReminderContext(
        val minutesSinceLastDrink: Long,
        val thresholdMinutes: Int,
        val goalMl: Int,
        val todayTotalMl: Int,
        val streakDays: Int,
        val scoreThreshold: Int = 45
    )

    suspend fun score(ctx: ReminderContext): Int {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val pattern = patternRepository.getByHour(hour)

        var score = 0

        // 1. Time factor — linear up to 2× the threshold (max 35)
        val timeFraction = (ctx.minutesSinceLastDrink.toFloat() / ctx.thresholdMinutes).coerceIn(0f, 2f)
        score += (timeFraction / 2f * 35).toInt()

        // 2. Goal deficit — the further behind the user is, the more urgent (max 20)
        val progress = (ctx.todayTotalMl.toFloat() / ctx.goalMl).coerceIn(0f, 1f)
        score += ((1f - progress) * 20).toInt()

        // 3. Pattern match — bonus if this is a known drinking hour (max 25)
        score += when {
            pattern == null -> 5                    // no data yet → neutral
            pattern.isTypicalDrinkingHour -> 25
            pattern.drinkCount >= 1 -> 10
            else -> 2
        }

        // 4. Response rate at this hour (max 15)
        val responseRate = pattern?.responseRate ?: 1f
        score += (responseRate * 15).toInt()

        // 5. Streak momentum (max 5)
        score += ctx.streakDays.coerceAtMost(5)

        return score.coerceIn(0, 100)
    }

    suspend fun shouldShow(ctx: ReminderContext): Boolean =
        score(ctx) >= ctx.scoreThreshold
}

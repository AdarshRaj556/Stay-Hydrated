package com.hydrationcompanion.provider

/**
 * Abstraction for AI-generated personalised hydration recommendations.
 * Implement with Claude API or any LLM when ready.
 */
interface AiRecommendationProvider {

    data class HydrationInsight(
        val headline: String,
        val body: String,
        val confidence: Float  // 0–1
    )

    /**
     * Generates a personalised insight based on the user's recent hydration history.
     *
     * @param dailyTotals List of (dayTimestamp, totalMl) for the past N days.
     * @param goalMl The user's daily goal.
     */
    suspend fun generateInsight(
        dailyTotals: List<Pair<Long, Int>>,
        goalMl: Int
    ): Result<HydrationInsight>

    /**
     * Generates a personalised notification message for the current context.
     */
    suspend fun generateNotificationMessage(
        minutesSinceLastDrink: Long,
        remainingMl: Int,
        streakDays: Int
    ): Result<String>
}

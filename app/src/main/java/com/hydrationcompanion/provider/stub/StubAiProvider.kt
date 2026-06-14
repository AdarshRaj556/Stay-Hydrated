package com.hydrationcompanion.provider.stub

import com.hydrationcompanion.provider.AiRecommendationProvider
import javax.inject.Inject

/** No-op AI provider. Replace with Claude API or any LLM integration when ready. */
class StubAiProvider @Inject constructor() : AiRecommendationProvider {

    override suspend fun generateInsight(
        dailyTotals: List<Pair<Long, Int>>,
        goalMl: Int
    ): Result<AiRecommendationProvider.HydrationInsight> =
        Result.failure(UnsupportedOperationException("AI recommendations not enabled yet"))

    override suspend fun generateNotificationMessage(
        minutesSinceLastDrink: Long,
        remainingMl: Int,
        streakDays: Int
    ): Result<String> =
        Result.failure(UnsupportedOperationException("AI recommendations not enabled yet"))
}

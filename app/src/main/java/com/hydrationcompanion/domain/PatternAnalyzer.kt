package com.hydrationcompanion.domain

import com.hydrationcompanion.data.entity.HydrationPattern
import com.hydrationcompanion.data.repository.PatternRepository
import com.hydrationcompanion.data.repository.WaterRepository
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Analyses historical [WaterEntry] records to build per-hour drinking patterns.
 * Called periodically by [HydrationCheckWorker] so the model stays fresh.
 */
@Singleton
class PatternAnalyzer @Inject constructor(
    private val waterRepository: WaterRepository,
    private val patternRepository: PatternRepository
) {

    /**
     * Re-computes all hourly patterns from the last [lookbackDays] days of data.
     * Results are upserted into the [HydrationPattern] table.
     */
    suspend fun refresh(lookbackDays: Int = 30) {
        val now = System.currentTimeMillis()
        val from = now - lookbackDays * 24 * 60 * 60_000L
        val entries = waterRepository.getEntriesInRange(from, now)

        // Group by hour of day
        val hourlyBuckets = HashMap<Int, MutableList<Int>>()
        val cal = Calendar.getInstance()
        entries.forEach { entry ->
            cal.timeInMillis = entry.timestamp
            val hour = cal.get(Calendar.HOUR_OF_DAY)
            hourlyBuckets.getOrPut(hour) { mutableListOf() }.add(entry.amountMl)
        }

        hourlyBuckets.forEach { (hour, amounts) ->
            val existing = patternRepository.getByHour(hour)
            val avg = amounts.average().toFloat()
            val updated = existing?.copy(
                avgIntakeMl = avg,
                drinkCount = amounts.size,
                lastUpdated = now
            ) ?: HydrationPattern(
                hourOfDay = hour,
                avgIntakeMl = avg,
                drinkCount = amounts.size,
                lastUpdated = now
            )
            patternRepository.upsert(updated)
        }
    }

    /**
     * Records that a reminder was shown or responded to at the current hour.
     */
    suspend fun recordReminderOutcome(accepted: Boolean) {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val existing = patternRepository.getByHour(hour) ?: HydrationPattern(
            hourOfDay = hour, lastUpdated = System.currentTimeMillis()
        )
        val updated = existing.copy(
            reminderShownCount = existing.reminderShownCount + 1,
            reminderAcceptedCount = if (accepted) existing.reminderAcceptedCount + 1
                                    else existing.reminderAcceptedCount,
            lastUpdated = System.currentTimeMillis()
        )
        patternRepository.upsert(updated)
    }
}

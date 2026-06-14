package com.hydrationcompanion.data.repository

import com.hydrationcompanion.data.dao.WaterEntryDao
import com.hydrationcompanion.data.entity.WaterEntry
import kotlinx.coroutines.flow.Flow
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WaterRepository @Inject constructor(
    private val dao: WaterEntryDao
) {

    fun observeTodayEntries(): Flow<List<WaterEntry>> =
        dao.observeTodayEntries(startOfToday())

    fun observeTodayTotal(): Flow<Int?> =
        dao.observeTodayTotal(startOfToday())

    suspend fun logWater(amountMl: Int, atTimestamp: Long = System.currentTimeMillis()) {
        dao.insert(WaterEntry(timestamp = atTimestamp, amountMl = amountMl))
    }

    suspend fun updateEntry(entry: WaterEntry) = dao.update(entry)

    suspend fun deleteEntry(entry: WaterEntry) = dao.delete(entry)

    suspend fun deleteById(id: Long) = dao.deleteById(id)

    suspend fun getById(id: Long): WaterEntry? = dao.getById(id)

    suspend fun getLastEntry(): WaterEntry? = dao.getLastEntry()

    suspend fun getAllEntries(): List<WaterEntry> = dao.getAll()

    suspend fun getEntriesInRange(from: Long, to: Long): List<WaterEntry> =
        dao.getEntriesInRange(from, to)

    /**
     * Returns a list of (dayStartMillis, totalMl) pairs, oldest first.
     * The last entry is always today.
     */
    suspend fun getDailyTotals(daysBack: Int): List<Pair<Long, Int>> {
        val result = mutableListOf<Pair<Long, Int>>()
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        cal.add(Calendar.DAY_OF_YEAR, -(daysBack - 1))

        repeat(daysBack) {
            val dayStart = cal.timeInMillis
            cal.add(Calendar.DAY_OF_YEAR, 1)
            val dayEnd = cal.timeInMillis
            val total = dao.getTotalInRange(dayStart, dayEnd) ?: 0
            result.add(Pair(dayStart, total))
        }
        return result
    }

    fun startOfToday(): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }
}

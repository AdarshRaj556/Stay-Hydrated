package com.hydrationcompanion.data.repository

import com.hydrationcompanion.data.dao.HydrationPatternDao
import com.hydrationcompanion.data.entity.HydrationPattern
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PatternRepository @Inject constructor(private val dao: HydrationPatternDao) {

    fun observeAll(): Flow<List<HydrationPattern>> = dao.observeAll()

    suspend fun getAll(): List<HydrationPattern> = dao.getAll()

    suspend fun getByHour(hour: Int): HydrationPattern? = dao.getByHour(hour)

    suspend fun upsert(pattern: HydrationPattern) = dao.upsert(pattern)

    suspend fun getTopDrinkingHours(limit: Int = 3): List<HydrationPattern> =
        dao.getTopByIntake(limit)

    suspend fun getConfirmedDrinkingHours(): List<HydrationPattern> =
        dao.getConfirmedDrinkingHours()

    suspend fun getMostCommonDrinkingHour(): Int? =
        dao.getTopByIntake(1).firstOrNull()?.hourOfDay

    suspend fun clearAll() = dao.clearAll()
}

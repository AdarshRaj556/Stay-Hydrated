package com.hydrationcompanion.data.dao

import androidx.room.*
import com.hydrationcompanion.data.entity.HydrationPattern
import kotlinx.coroutines.flow.Flow

@Dao
interface HydrationPatternDao {

    @Query("SELECT * FROM hydration_patterns ORDER BY hourOfDay ASC")
    fun observeAll(): Flow<List<HydrationPattern>>

    @Query("SELECT * FROM hydration_patterns ORDER BY hourOfDay ASC")
    suspend fun getAll(): List<HydrationPattern>

    @Query("SELECT * FROM hydration_patterns WHERE hourOfDay = :hour LIMIT 1")
    suspend fun getByHour(hour: Int): HydrationPattern?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(pattern: HydrationPattern)

    @Query("SELECT * FROM hydration_patterns ORDER BY avgIntakeMl DESC LIMIT :limit")
    suspend fun getTopByIntake(limit: Int = 3): List<HydrationPattern>

    @Query("SELECT * FROM hydration_patterns WHERE drinkCount >= 3 ORDER BY avgIntakeMl DESC")
    suspend fun getConfirmedDrinkingHours(): List<HydrationPattern>

    @Query("DELETE FROM hydration_patterns")
    suspend fun clearAll()
}

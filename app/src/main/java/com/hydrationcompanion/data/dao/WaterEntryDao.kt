package com.hydrationcompanion.data.dao

import androidx.room.*
import com.hydrationcompanion.data.entity.WaterEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterEntryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: WaterEntry): Long

    @Update
    suspend fun update(entry: WaterEntry)

    @Delete
    suspend fun delete(entry: WaterEntry)

    @Query("DELETE FROM water_entries WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM water_entries WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): WaterEntry?

    @Query("SELECT * FROM water_entries WHERE timestamp >= :startOfDay ORDER BY timestamp DESC")
    fun observeTodayEntries(startOfDay: Long): Flow<List<WaterEntry>>

    @Query("SELECT * FROM water_entries ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLastEntry(): WaterEntry?

    @Query("SELECT SUM(amountMl) FROM water_entries WHERE timestamp >= :startOfDay")
    fun observeTodayTotal(startOfDay: Long): Flow<Int?>

    @Query("SELECT * FROM water_entries WHERE timestamp >= :from AND timestamp < :to ORDER BY timestamp ASC")
    suspend fun getEntriesInRange(from: Long, to: Long): List<WaterEntry>

    @Query("SELECT SUM(amountMl) FROM water_entries WHERE timestamp >= :from AND timestamp < :to")
    suspend fun getTotalInRange(from: Long, to: Long): Int?

    @Query("SELECT * FROM water_entries ORDER BY timestamp DESC")
    suspend fun getAll(): List<WaterEntry>

    @Query("DELETE FROM water_entries WHERE timestamp < :before")
    suspend fun deleteOlderThan(before: Long)
}

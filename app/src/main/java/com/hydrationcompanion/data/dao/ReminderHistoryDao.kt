package com.hydrationcompanion.data.dao

import androidx.room.*
import com.hydrationcompanion.data.entity.ReminderHistory
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderHistoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(history: ReminderHistory): Long

    @Query("SELECT * FROM reminder_history ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLastReminder(): ReminderHistory?

    @Query("SELECT COUNT(*) FROM reminder_history WHERE timestamp >= :startOfDay AND actionTaken = 'SHOWN'")
    suspend fun countShownToday(startOfDay: Long): Int

    @Query("SELECT * FROM reminder_history WHERE timestamp >= :startOfDay ORDER BY timestamp DESC")
    fun observeToday(startOfDay: Long): Flow<List<ReminderHistory>>

    @Query("DELETE FROM reminder_history WHERE timestamp < :before")
    suspend fun deleteOlderThan(before: Long)
}

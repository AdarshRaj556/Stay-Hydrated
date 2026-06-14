package com.hydrationcompanion.data.dao

import androidx.room.*
import com.hydrationcompanion.data.entity.Bottle
import kotlinx.coroutines.flow.Flow

@Dao
interface BottleDao {

    @Query("SELECT * FROM bottles ORDER BY volumeMl ASC")
    fun observeAll(): Flow<List<Bottle>>

    @Query("SELECT * FROM bottles ORDER BY volumeMl ASC")
    suspend fun getAll(): List<Bottle>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(bottle: Bottle): Long

    @Update
    suspend fun update(bottle: Bottle)

    @Delete
    suspend fun delete(bottle: Bottle)

    @Query("DELETE FROM bottles WHERE isPreset = 0")
    suspend fun deleteAllCustom()

    @Query("SELECT COUNT(*) FROM bottles WHERE isPreset = 1")
    suspend fun countPresets(): Int
}

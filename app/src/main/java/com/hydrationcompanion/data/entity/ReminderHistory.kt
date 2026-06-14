package com.hydrationcompanion.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reminder_history")
data class ReminderHistory(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val actionTaken: String  // SHOWN | JUST_NOW | 30_MIN_AGO | 1_HOUR_AGO | IGNORE
)

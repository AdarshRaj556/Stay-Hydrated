package com.hydrationcompanion.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Represents a named container the user drinks from.
 * Preset bottles ship with the app; user-created bottles have isPreset = false.
 */
@Entity(tableName = "bottles")
data class Bottle(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val volumeMl: Int,
    val emoji: String = "🫙",
    val isPreset: Boolean = false
)

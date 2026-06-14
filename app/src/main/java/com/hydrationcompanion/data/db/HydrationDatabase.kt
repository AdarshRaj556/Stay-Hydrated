package com.hydrationcompanion.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.hydrationcompanion.data.dao.AppSettingsDao
import com.hydrationcompanion.data.dao.BottleDao
import com.hydrationcompanion.data.dao.HydrationPatternDao
import com.hydrationcompanion.data.dao.ReminderHistoryDao
import com.hydrationcompanion.data.dao.WaterEntryDao
import com.hydrationcompanion.data.entity.AppSettings
import com.hydrationcompanion.data.entity.Bottle
import com.hydrationcompanion.data.entity.HydrationPattern
import com.hydrationcompanion.data.entity.ReminderHistory
import com.hydrationcompanion.data.entity.WaterEntry

@Database(
    entities = [
        WaterEntry::class,
        AppSettings::class,
        ReminderHistory::class,
        Bottle::class,
        HydrationPattern::class
    ],
    version = 2,
    exportSchema = false
)
abstract class HydrationDatabase : RoomDatabase() {
    abstract fun waterEntryDao(): WaterEntryDao
    abstract fun appSettingsDao(): AppSettingsDao
    abstract fun reminderHistoryDao(): ReminderHistoryDao
    abstract fun bottleDao(): BottleDao
    abstract fun hydrationPatternDao(): HydrationPatternDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // Bottle table
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS bottles (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        name TEXT NOT NULL,
                        volumeMl INTEGER NOT NULL,
                        emoji TEXT NOT NULL DEFAULT '🫙',
                        isPreset INTEGER NOT NULL DEFAULT 0
                    )
                """.trimIndent())

                // HydrationPattern table
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS hydration_patterns (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        hourOfDay INTEGER NOT NULL,
                        avgIntakeMl REAL NOT NULL DEFAULT 0,
                        drinkCount INTEGER NOT NULL DEFAULT 0,
                        reminderShownCount INTEGER NOT NULL DEFAULT 0,
                        reminderAcceptedCount INTEGER NOT NULL DEFAULT 0,
                        lastUpdated INTEGER NOT NULL
                    )
                """.trimIndent())
                db.execSQL(
                    "CREATE UNIQUE INDEX IF NOT EXISTS idx_patterns_hour ON hydration_patterns(hourOfDay)"
                )

                // New columns on app_settings
                db.execSQL("ALTER TABLE app_settings ADD COLUMN quietHoursEnabled INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE app_settings ADD COLUMN quietHoursStart INTEGER NOT NULL DEFAULT 23")
                db.execSQL("ALTER TABLE app_settings ADD COLUMN quietHoursEnd INTEGER NOT NULL DEFAULT 8")
                db.execSQL("ALTER TABLE app_settings ADD COLUMN weekendRemindersEnabled INTEGER NOT NULL DEFAULT 1")
                db.execSQL("ALTER TABLE app_settings ADD COLUMN reminderFrequencyMinutes INTEGER NOT NULL DEFAULT 15")
                db.execSQL("ALTER TABLE app_settings ADD COLUMN activeBottleId INTEGER NOT NULL DEFAULT -1")
                db.execSQL("ALTER TABLE app_settings ADD COLUMN reminderScoreThreshold INTEGER NOT NULL DEFAULT 45")

                // Seed default bottles
                listOf(
                    Triple("Small Cup", 100, "☕"),
                    Triple("Standard Glass", 250, "🥛"),
                    Triple("Water Bottle", 500, "🫙"),
                    Triple("Large Bottle", 750, "🍶"),
                    Triple("1L Bottle", 1000, "🏺")
                ).forEach { (name, ml, emoji) ->
                    db.execSQL(
                        "INSERT INTO bottles(name,volumeMl,emoji,isPreset) VALUES('$name',$ml,'$emoji',1)"
                    )
                }
            }
        }
    }
}

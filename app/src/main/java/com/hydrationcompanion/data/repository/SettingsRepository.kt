package com.hydrationcompanion.data.repository

import com.hydrationcompanion.data.dao.AppSettingsDao
import com.hydrationcompanion.data.dao.ReminderHistoryDao
import com.hydrationcompanion.data.entity.AppSettings
import com.hydrationcompanion.data.entity.ReminderHistory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepository @Inject constructor(
    private val settingsDao: AppSettingsDao,
    private val reminderHistoryDao: ReminderHistoryDao
) {

    fun observeSettings(): Flow<AppSettings> =
        settingsDao.observe().map { it ?: AppSettings() }

    suspend fun getSettings(): AppSettings =
        settingsDao.get() ?: AppSettings()

    suspend fun saveSettings(settings: AppSettings) =
        settingsDao.upsert(settings)

    suspend fun recordReminderShown() =
        reminderHistoryDao.insert(ReminderHistory(actionTaken = "SHOWN"))

    suspend fun recordReminderAction(action: String) =
        reminderHistoryDao.insert(ReminderHistory(actionTaken = action))

    suspend fun getLastReminder(): ReminderHistory? =
        reminderHistoryDao.getLastReminder()

    suspend fun countRemindersShownToday(startOfDay: Long): Int =
        reminderHistoryDao.countShownToday(startOfDay)
}

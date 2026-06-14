package com.hydrationcompanion.ui.settings

import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hydrationcompanion.data.entity.AppSettings
import com.hydrationcompanion.data.repository.PatternRepository
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.service.BatteryOptimizationHelper
import com.hydrationcompanion.service.ExportHelper
import com.hydrationcompanion.service.UsageStatsHelper
import com.hydrationcompanion.service.WorkerScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val settings: AppSettings = AppSettings(),
    val isBatteryOptimized: Boolean = false,
    val hasUsageAccess: Boolean = true,
    val exportMessage: String? = null,
    val shareIntent: Intent? = null
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val settingsRepository: SettingsRepository,
    private val patternRepository: PatternRepository,
    private val workerScheduler: WorkerScheduler,
    private val exportHelper: ExportHelper
) : ViewModel() {

    private val _message = MutableStateFlow<String?>(null)
    private val _shareIntent = MutableStateFlow<Intent?>(null)

    val uiState: StateFlow<SettingsUiState> = combine(
        settingsRepository.observeSettings(),
        _message,
        _shareIntent
    ) { settings, msg, intent ->
        SettingsUiState(
            settings = settings,
            isBatteryOptimized = BatteryOptimizationHelper.isOptimized(context),
            hasUsageAccess = UsageStatsHelper.hasUsageAccessPermission(context),
            exportMessage = msg,
            shareIntent = intent
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SettingsUiState())

    // ── Hydration settings ─────────────────────────────────────────────────
    fun updateDailyGoal(ml: Int) = update { it.copy(dailyGoalMl = ml) }
    fun updateThreshold(minutes: Int) = update { it.copy(reminderThresholdMinutes = minutes) }
    fun updateCooldown(minutes: Int) = update { it.copy(cooldownMinutes = minutes) }
    fun updateSound(enabled: Boolean) = update { it.copy(notificationSound = enabled) }
    fun updateVibration(enabled: Boolean) = update { it.copy(notificationVibration = enabled) }

    // ── Quiet hours ────────────────────────────────────────────────────────
    fun updateQuietHoursEnabled(enabled: Boolean) = update { it.copy(quietHoursEnabled = enabled) }
    fun updateQuietHoursStart(hour: Int) = update { it.copy(quietHoursStart = hour) }
    fun updateQuietHoursEnd(hour: Int) = update { it.copy(quietHoursEnd = hour) }

    // ── Schedule ───────────────────────────────────────────────────────────
    fun updateWeekendReminders(enabled: Boolean) = update { it.copy(weekendRemindersEnabled = enabled) }
    fun updateReminderFrequency(minutes: Int) {
        update { it.copy(reminderFrequencyMinutes = minutes) }
        workerScheduler.schedule(minutes.toLong())
    }

    // ── Trigger apps ───────────────────────────────────────────────────────
    fun toggleTriggerApp(packageName: String) {
        val apps = uiState.value.settings.enabledAppSet().toMutableSet()
        if (packageName in apps) apps.remove(packageName) else apps.add(packageName)
        update { it.copy(enabledTriggerApps = apps.joinToString(",")) }
    }

    // ── Advanced ───────────────────────────────────────────────────────────
    fun resetAnalytics() {
        viewModelScope.launch {
            patternRepository.clearAll()
            _message.value = "Analytics data cleared."
        }
    }

    // ── Export ─────────────────────────────────────────────────────────────
    fun exportCsv() {
        viewModelScope.launch {
            runCatching {
                val uri = exportHelper.exportCsv()
                val intent = exportHelper.buildShareIntent(uri, "text/csv")
                _shareIntent.value = intent
            }.onFailure {
                _message.value = "Export failed: ${it.message}"
            }
        }
    }

    fun exportBackup() {
        viewModelScope.launch {
            runCatching {
                val uri = exportHelper.exportBackup()
                val intent = exportHelper.buildShareIntent(uri, "application/json")
                _shareIntent.value = intent
            }.onFailure {
                _message.value = "Backup failed: ${it.message}"
            }
        }
    }

    fun clearShareIntent() { _shareIntent.value = null }
    fun clearMessage() { _message.value = null }

    private fun update(transform: (AppSettings) -> AppSettings) {
        viewModelScope.launch {
            settingsRepository.saveSettings(transform(uiState.value.settings))
        }
    }
}

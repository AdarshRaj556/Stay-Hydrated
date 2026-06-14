package com.hydrationcompanion.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hydrationcompanion.data.entity.AppSettings
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.service.WorkerScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class OnboardingUiState(
    val dailyGoalMl: Int = 2500,
    val reminderThresholdMinutes: Int = 120,
    val isSaving: Boolean = false
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val workerScheduler: WorkerScheduler
) : ViewModel() {

    private val _state = MutableStateFlow(OnboardingUiState())
    val state = _state.asStateFlow()

    fun setDailyGoal(ml: Int) {
        _state.update { it.copy(dailyGoalMl = ml) }
    }

    fun setReminderThreshold(minutes: Int) {
        _state.update { it.copy(reminderThresholdMinutes = minutes) }
    }

    fun completeOnboarding(onDone: () -> Unit) {
        viewModelScope.launch {
            _state.update { it.copy(isSaving = true) }
            val s = _state.value
            settingsRepository.saveSettings(
                AppSettings(
                    dailyGoalMl = s.dailyGoalMl,
                    reminderThresholdMinutes = s.reminderThresholdMinutes,
                    onboardingComplete = true
                )
            )
            workerScheduler.schedule()
            onDone()
        }
    }
}

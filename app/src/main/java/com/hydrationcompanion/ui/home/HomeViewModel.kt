package com.hydrationcompanion.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hydrationcompanion.data.entity.AppSettings
import com.hydrationcompanion.data.entity.Bottle
import com.hydrationcompanion.data.repository.BottleRepository
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.data.repository.WaterRepository
import com.hydrationcompanion.domain.HydrationEngine
import com.hydrationcompanion.domain.model.HydrationState
import com.hydrationcompanion.domain.model.RecoveryState
import com.hydrationcompanion.service.PendingLogEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val hydrationState: HydrationState = HydrationState(),
    val settings: AppSettings = AppSettings(),
    val bottles: List<Bottle> = emptyList(),
    val activeBottle: Bottle? = null,
    val recoveryState: RecoveryState? = null,
    val streakDays: Int = 0,
    val longestStreak: Int = 0,
    val showCustomAmountDialog: Boolean = false,
    val customAmountInput: String = "",
    val goalJustAchieved: Boolean = false,
    // non-null when opened via notification action — timestamp to log at
    val pendingLogTimestampMs: Long? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository,
    private val bottleRepository: BottleRepository,
    private val hydrationEngine: HydrationEngine,
    private val pendingLogEvent: PendingLogEvent
) : ViewModel() {

    private val _showCustomDialog = MutableStateFlow(false)
    private val _customInput = MutableStateFlow("")
    private val _goalJustAchieved = MutableStateFlow(false)
    private var _previousGoalReached = false

    val uiState: StateFlow<HomeUiState> = combine(
        waterRepository.observeTodayTotal(),
        waterRepository.observeTodayEntries(),
        settingsRepository.observeSettings(),
        bottleRepository.observeAll(),
        combine(_showCustomDialog, _customInput, _goalJustAchieved,
                pendingLogEvent.timestampMs) { show, input, goal, ts ->
            listOf<Any?>(show, input, goal, ts)
        }
    ) { total, entries, settings, bottles, extras ->
        val showDialog = extras[0] as Boolean
        val customInput = extras[1] as String
        val goalAchieved = extras[2] as Boolean
        val pendingTs = extras[3] as Long?

        val todayMl = total ?: 0
        val lastEntry = entries.maxByOrNull { it.timestamp }
        val goalMl = settings.dailyGoalMl
        val activeBottle = bottles.firstOrNull { it.id == settings.activeBottleId }
        val recovery = if (todayMl < goalMl) hydrationEngine.computeRecoveryState(todayMl, goalMl) else null

        HomeUiState(
            hydrationState = HydrationState(
                todayTotalMl = todayMl,
                dailyGoalMl = goalMl,
                lastDrinkTimestamp = lastEntry?.timestamp
            ),
            settings = settings,
            bottles = bottles,
            activeBottle = activeBottle,
            recoveryState = recovery,
            showCustomAmountDialog = showDialog || pendingTs != null,
            customAmountInput = customInput,
            goalJustAchieved = goalAchieved,
            pendingLogTimestampMs = pendingTs
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    init {
        viewModelScope.launch {
            waterRepository.observeTodayTotal().collect { total ->
                val ml = total ?: 0
                val goal = settingsRepository.getSettings().dailyGoalMl
                val isReached = ml >= goal
                if (isReached && !_previousGoalReached) {
                    _goalJustAchieved.value = true
                }
                _previousGoalReached = isReached
            }
        }
    }

    fun logWater(amountMl: Int) {
        viewModelScope.launch { waterRepository.logWater(amountMl) }
    }

    private fun logWaterAt(amountMl: Int, timestampMs: Long) {
        viewModelScope.launch { waterRepository.logWater(amountMl, timestampMs) }
    }

    fun logActiveBottle() {
        val bottle = uiState.value.activeBottle ?: return
        logWater(bottle.volumeMl)
    }

    fun dismissConfetti() {
        _goalJustAchieved.value = false
    }

    fun showCustomAmountDialog() {
        _customInput.value = ""
        _showCustomDialog.value = true
    }

    fun dismissCustomAmountDialog() {
        _showCustomDialog.value = false
        pendingLogEvent.consume()
    }

    fun onCustomAmountChange(value: String) {
        _customInput.value = value.filter { it.isDigit() }.take(4)
    }

    fun submitCustomAmount() {
        val amount = _customInput.value.toIntOrNull() ?: return
        if (amount in 1..5000) {
            val pendingTs = uiState.value.pendingLogTimestampMs
            if (pendingTs != null) {
                logWaterAt(amount, pendingTs)
                pendingLogEvent.consume()
            } else {
                logWater(amount)
            }
        }
        _showCustomDialog.value = false
    }

}

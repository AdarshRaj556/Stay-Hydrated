package com.hydrationcompanion.ui.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hydrationcompanion.data.entity.HydrationPattern
import com.hydrationcompanion.data.repository.PatternRepository
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.data.repository.WaterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

data class StatsUiState(
    val weeklyData: List<Pair<String, Int>> = emptyList(),
    val monthlyData: List<Pair<String, Int>> = emptyList(),
    // Summary metrics
    val averageDailyMl: Int = 0,
    val bestDayMl: Int = 0,
    val worstDayMl: Int = 0,
    val weekTotalMl: Int = 0,
    val monthTotalMl: Int = 0,
    val goalMl: Int = 2500,
    // Streaks
    val currentStreakDays: Int = 0,
    val longestStreakDays: Int = 0,
    // Advanced metrics
    val mostCommonDrinkingHour: Int? = null,
    val reminderResponseRate: Float = 0f,
    val hourlyPatterns: List<HydrationPattern> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class StatsViewModel @Inject constructor(
    private val waterRepository: WaterRepository,
    private val settingsRepository: SettingsRepository,
    private val patternRepository: PatternRepository
) : ViewModel() {

    private val _state = MutableStateFlow(StatsUiState())
    val state: StateFlow<StatsUiState> = _state.asStateFlow()

    init { loadStats() }

    private fun loadStats() {
        viewModelScope.launch {
            val settings = settingsRepository.getSettings()
            val goalMl = settings.dailyGoalMl

            val weeklyRaw = waterRepository.getDailyTotals(7)
            val monthlyRaw = waterRepository.getDailyTotals(30)
            val patterns = patternRepository.getAll()

            val dayFmt = SimpleDateFormat("EEE", Locale.getDefault())
            val weekFmt = SimpleDateFormat("d MMM", Locale.getDefault())

            val weeklyData = weeklyRaw.map { (ts, ml) -> dayFmt.format(Date(ts)) to ml }
            val monthlyData = monthlyRaw.map { (ts, ml) -> weekFmt.format(Date(ts)) to ml }

            val weekTotal = weeklyRaw.sumOf { it.second }
            val monthTotal = monthlyRaw.sumOf { it.second }

            val nonZeroDays = monthlyRaw.filter { it.second > 0 }
            val avgDaily = if (nonZeroDays.isNotEmpty()) nonZeroDays.sumOf { it.second } / nonZeroDays.size else 0
            val bestDay = monthlyRaw.maxOfOrNull { it.second } ?: 0
            val worstDay = nonZeroDays.minOfOrNull { it.second } ?: 0

            // Streak
            var currentStreak = 0
            var longestStreak = 0
            var tempStreak = 0
            for ((index, pair) in monthlyRaw.reversed().withIndex()) {
                if (pair.second >= goalMl) {
                    tempStreak++
                    if (index == 0) currentStreak = tempStreak
                    if (tempStreak > longestStreak) longestStreak = tempStreak
                } else {
                    if (index == 0) currentStreak = 0
                    if (tempStreak > longestStreak) longestStreak = tempStreak
                    tempStreak = 0
                }
            }

            // Reminder response rate
            val totalShown = patterns.sumOf { it.reminderShownCount }
            val totalAccepted = patterns.sumOf { it.reminderAcceptedCount }
            val responseRate = if (totalShown > 0) totalAccepted.toFloat() / totalShown else 0f

            // Most common drinking hour
            val topHour = patternRepository.getMostCommonDrinkingHour()

            _state.value = StatsUiState(
                weeklyData = weeklyData,
                monthlyData = monthlyData,
                averageDailyMl = avgDaily,
                bestDayMl = bestDay,
                worstDayMl = worstDay,
                weekTotalMl = weekTotal,
                monthTotalMl = monthTotal,
                goalMl = goalMl,
                currentStreakDays = currentStreak,
                longestStreakDays = longestStreak,
                mostCommonDrinkingHour = topHour,
                reminderResponseRate = responseRate,
                hourlyPatterns = patterns,
                isLoading = false
            )
        }
    }

    fun refresh() = loadStats()
}

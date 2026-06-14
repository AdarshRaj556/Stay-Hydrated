package com.hydrationcompanion.ui.timeline

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hydrationcompanion.data.entity.WaterEntry
import com.hydrationcompanion.data.repository.WaterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

data class TimelineEntry(
    val entry: WaterEntry,
    val formattedTime: String,
    val formattedDate: String,
    val runningTotalMl: Int
)

data class TimelineUiState(
    val entries: List<TimelineEntry> = emptyList(),
    val totalTodayMl: Int = 0,
    val editingEntry: WaterEntry? = null,
    val editAmountInput: String = ""
)

@HiltViewModel
class TimelineViewModel @Inject constructor(
    private val waterRepository: WaterRepository
) : ViewModel() {

    private val timeFmt = SimpleDateFormat("h:mm a", Locale.getDefault())
    private val dateFmt = SimpleDateFormat("MMM d", Locale.getDefault())

    private val _editing = MutableStateFlow<WaterEntry?>(null)
    private val _editInput = MutableStateFlow("")

    val uiState: StateFlow<TimelineUiState> = combine(
        waterRepository.observeTodayEntries(),
        _editing,
        _editInput
    ) { rawEntries, editing, input ->
        val sorted = rawEntries.sortedByDescending { it.timestamp }
        var running = sorted.sumOf { it.amountMl }
        val mapped = sorted.map { e ->
            val tl = TimelineEntry(
                entry = e,
                formattedTime = timeFmt.format(Date(e.timestamp)),
                formattedDate = dateFmt.format(Date(e.timestamp)),
                runningTotalMl = running.also { running -= e.amountMl }
            )
            tl
        }
        TimelineUiState(
            entries = mapped,
            totalTodayMl = rawEntries.sumOf { it.amountMl },
            editingEntry = editing,
            editAmountInput = input
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), TimelineUiState())

    fun delete(entry: WaterEntry) {
        viewModelScope.launch { waterRepository.deleteEntry(entry) }
    }

    fun startEdit(entry: WaterEntry) {
        _editing.value = entry
        _editInput.value = entry.amountMl.toString()
    }

    fun onEditAmountChange(value: String) {
        _editInput.value = value.filter { it.isDigit() }.take(4)
    }

    fun confirmEdit() {
        val entry = _editing.value ?: return
        val amount = _editInput.value.toIntOrNull() ?: return
        if (amount !in 1..5000) return
        viewModelScope.launch {
            waterRepository.updateEntry(entry.copy(amountMl = amount))
            _editing.value = null
        }
    }

    fun cancelEdit() {
        _editing.value = null
    }
}

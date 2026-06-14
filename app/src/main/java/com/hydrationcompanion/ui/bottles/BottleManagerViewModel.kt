package com.hydrationcompanion.ui.bottles

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hydrationcompanion.data.entity.Bottle
import com.hydrationcompanion.data.repository.BottleRepository
import com.hydrationcompanion.data.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class BottleManagerUiState(
    val bottles: List<Bottle> = emptyList(),
    val activeBottleId: Long = -1L,
    val showAddDialog: Boolean = false,
    val newBottleName: String = "",
    val newBottleVolume: String = "",
    val newBottleEmoji: String = "🫙"
)

@HiltViewModel
class BottleManagerViewModel @Inject constructor(
    private val bottleRepository: BottleRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _dialogState = MutableStateFlow(Triple(false, "", ""))
    private val _newEmoji = MutableStateFlow("🫙")

    val uiState: StateFlow<BottleManagerUiState> = combine(
        bottleRepository.observeAll(),
        settingsRepository.observeSettings(),
        _dialogState,
        _newEmoji
    ) { bottles, settings, (show, name, vol), emoji ->
        BottleManagerUiState(
            bottles = bottles,
            activeBottleId = settings.activeBottleId,
            showAddDialog = show,
            newBottleName = name,
            newBottleVolume = vol,
            newBottleEmoji = emoji
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), BottleManagerUiState())

    fun selectBottle(bottleId: Long) {
        viewModelScope.launch {
            val s = settingsRepository.getSettings()
            val newId = if (s.activeBottleId == bottleId) -1L else bottleId
            settingsRepository.saveSettings(s.copy(activeBottleId = newId))
        }
    }

    fun deleteBottle(bottle: Bottle) {
        if (bottle.isPreset) return  // never delete presets
        viewModelScope.launch {
            bottleRepository.delete(bottle)
            val s = settingsRepository.getSettings()
            if (s.activeBottleId == bottle.id) {
                settingsRepository.saveSettings(s.copy(activeBottleId = -1L))
            }
        }
    }

    fun showAddDialog() = _dialogState.update { it.copy(first = true) }
    fun dismissAddDialog() = _dialogState.update { it.copy(first = false, second = "", third = "") }
    fun onNameChange(v: String) = _dialogState.update { it.copy(second = v) }
    fun onVolumeChange(v: String) = _dialogState.update { it.copy(third = v.filter { c -> c.isDigit() }.take(4)) }
    fun onEmojiChange(v: String) = _newEmoji.update { v }

    fun confirmAdd() {
        val (_, name, vol) = _dialogState.value
        val emoji = _newEmoji.value
        val volumeMl = vol.toIntOrNull() ?: return
        if (volumeMl !in 50..3000 || name.isBlank()) return
        viewModelScope.launch {
            bottleRepository.add(Bottle(name = name.trim(), volumeMl = volumeMl, emoji = emoji))
            dismissAddDialog()
        }
    }
}

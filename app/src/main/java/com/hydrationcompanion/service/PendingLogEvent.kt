package com.hydrationcompanion.service

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PendingLogEvent @Inject constructor() {
    private val _timestampMs = MutableStateFlow<Long?>(null)
    val timestampMs: StateFlow<Long?> = _timestampMs.asStateFlow()

    fun post(timestampMs: Long) { _timestampMs.value = timestampMs }
    fun consume() { _timestampMs.value = null }
}

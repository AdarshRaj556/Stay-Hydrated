package com.hydrationcompanion.domain.model

/**
 * Describes how far behind the user is relative to the expected pace for the current time.
 * Computed in [com.hydrationcompanion.domain.HydrationEngine.computeRecoveryState].
 */
data class RecoveryState(
    val expectedByNowMl: Int,
    val actualMl: Int,
    val deficitMl: Int,
    val suggestedNextMl: Int
) {
    val isBehind: Boolean get() = deficitMl > 150
    val isSignificantlyBehind: Boolean get() = deficitMl > 400
}

package com.hydrationcompanion.provider

/**
 * Abstraction for physical activity recognition.
 * Implement with Google Activity Recognition API when ready.
 */
interface ActivityProvider {

    enum class ActivityType {
        STILL, WALKING, RUNNING, CYCLING, IN_VEHICLE, UNKNOWN
    }

    /**
     * Returns the user's current detected activity, or [ActivityType.UNKNOWN]
     * if the API is unavailable or permission is not granted.
     */
    suspend fun getCurrentActivity(): ActivityType

    /** Returns true when the user has been physically active recently. */
    suspend fun isActiveRightNow(): Boolean =
        getCurrentActivity() in listOf(ActivityType.WALKING, ActivityType.RUNNING, ActivityType.CYCLING)
}

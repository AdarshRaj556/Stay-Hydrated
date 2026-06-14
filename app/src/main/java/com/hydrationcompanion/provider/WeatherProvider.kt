package com.hydrationcompanion.provider

/**
 * Abstraction for weather data that can influence hydration recommendations.
 * Implement with a real weather API (e.g. OpenWeatherMap) when ready.
 */
interface WeatherProvider {
    /**
     * Returns the current temperature in Celsius at the user's location,
     * or null if unavailable.
     */
    suspend fun getCurrentTemperatureCelsius(): Float?

    /** Returns true when it is hot outside (temp ≥ 30 °C). */
    suspend fun isHotOutside(): Boolean = (getCurrentTemperatureCelsius() ?: 0f) >= 30f
}

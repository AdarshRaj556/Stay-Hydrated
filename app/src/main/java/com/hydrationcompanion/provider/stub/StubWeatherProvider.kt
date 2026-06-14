package com.hydrationcompanion.provider.stub

import com.hydrationcompanion.provider.WeatherProvider
import javax.inject.Inject

/** No-op weather provider. Replace with a real implementation when adding weather features. */
class StubWeatherProvider @Inject constructor() : WeatherProvider {
    override suspend fun getCurrentTemperatureCelsius(): Float? = null
}

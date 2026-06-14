package com.hydrationcompanion.provider.stub

import com.hydrationcompanion.provider.ActivityProvider
import javax.inject.Inject

/** No-op activity provider. Replace with Google Activity Recognition when integrating. */
class StubActivityProvider @Inject constructor() : ActivityProvider {
    override suspend fun getCurrentActivity(): ActivityProvider.ActivityType =
        ActivityProvider.ActivityType.UNKNOWN
}

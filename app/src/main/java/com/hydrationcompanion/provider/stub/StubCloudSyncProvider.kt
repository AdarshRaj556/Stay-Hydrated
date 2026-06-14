package com.hydrationcompanion.provider.stub

import com.hydrationcompanion.data.entity.WaterEntry
import com.hydrationcompanion.provider.CloudSyncProvider
import javax.inject.Inject

/** No-op cloud sync provider. Replace with Firebase Firestore implementation when ready. */
class StubCloudSyncProvider @Inject constructor() : CloudSyncProvider {
    override suspend fun isAuthenticated(): Boolean = false
    override suspend fun syncEntries(entries: List<WaterEntry>): Result<Unit> =
        Result.failure(UnsupportedOperationException("Cloud sync not implemented yet"))
    override suspend fun fetchEntriesSince(sinceTimestamp: Long): Result<List<WaterEntry>> =
        Result.failure(UnsupportedOperationException("Cloud sync not implemented yet"))
    override suspend fun signIn(): Result<Unit> =
        Result.failure(UnsupportedOperationException("Cloud sync not implemented yet"))
    override suspend fun signOut() {}
}

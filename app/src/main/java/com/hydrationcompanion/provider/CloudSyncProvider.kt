package com.hydrationcompanion.provider

import com.hydrationcompanion.data.entity.WaterEntry

/**
 * Abstraction for cloud synchronisation.
 * Implement with Firebase Firestore or any backend when ready.
 * [ExportHelper] backs up locally; this interface adds remote sync.
 */
interface CloudSyncProvider {

    /** Returns true if the user is authenticated with the cloud service. */
    suspend fun isAuthenticated(): Boolean

    /** Pushes local entries that have not yet been synced to the cloud. */
    suspend fun syncEntries(entries: List<WaterEntry>): Result<Unit>

    /** Pulls entries from the cloud that are newer than [sinceTimestamp]. */
    suspend fun fetchEntriesSince(sinceTimestamp: Long): Result<List<WaterEntry>>

    /** Signs the user in; implementation handles auth UI externally. */
    suspend fun signIn(): Result<Unit>

    /** Signs the user out and clears cached credentials. */
    suspend fun signOut()
}

package com.hydrationcompanion.service

import android.content.Context
import androidx.work.*
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Schedules and cancels the app's WorkManager jobs.
 */
@Singleton
class WorkerScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        private const val CHECK_WORKER_NAME = "HydrationPeriodicCheck"
        private const val MISSED_DAY_WORKER_NAME = "MissedDayCheck"
        private const val TRIGGER_WORKER_NAME = "TriggerAppCheck"
    }

    /** Schedules the main hydration check at the given frequency (default 15 min). */
    fun schedule(frequencyMinutes: Long = 15) {
        val request = PeriodicWorkRequestBuilder<HydrationCheckWorker>(
            frequencyMinutes.coerceAtLeast(15), TimeUnit.MINUTES
        )
            .setConstraints(Constraints.NONE)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            CHECK_WORKER_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )

        scheduleMissedDayWorker()
        scheduleTriggerAppWorker()
    }

    /** Checks every 15 min if a trigger app was used and last drink > threshold. */
    private fun scheduleTriggerAppWorker() {
        val request = PeriodicWorkRequestBuilder<TriggerAppWorker>(15, TimeUnit.MINUTES)
            .setConstraints(Constraints.NONE)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            TRIGGER_WORKER_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }

    /** Schedules the missed-day detection worker (once daily, at the next 10 AM). */
    private fun scheduleMissedDayWorker() {
        val request = PeriodicWorkRequestBuilder<MissedDayWorker>(1, TimeUnit.DAYS)
            .setInitialDelay(calculateDelayToTenAm(), TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            MISSED_DAY_WORKER_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }

    fun cancel() {
        WorkManager.getInstance(context).cancelUniqueWork(CHECK_WORKER_NAME)
        WorkManager.getInstance(context).cancelUniqueWork(MISSED_DAY_WORKER_NAME)
        WorkManager.getInstance(context).cancelUniqueWork(TRIGGER_WORKER_NAME)
    }

    private fun calculateDelayToTenAm(): Long {
        val now = System.currentTimeMillis()
        val cal = java.util.Calendar.getInstance()
        cal.set(java.util.Calendar.HOUR_OF_DAY, 10)
        cal.set(java.util.Calendar.MINUTE, 0)
        cal.set(java.util.Calendar.SECOND, 0)
        if (cal.timeInMillis <= now) cal.add(java.util.Calendar.DAY_OF_YEAR, 1)
        return cal.timeInMillis - now
    }
}

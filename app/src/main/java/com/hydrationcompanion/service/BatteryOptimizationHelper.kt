package com.hydrationcompanion.service

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings

/**
 * Utilities for detecting and directing the user to fix battery optimisation,
 * which can prevent WorkManager from running on-time on some OEMs.
 */
object BatteryOptimizationHelper {

    /** Returns true if battery optimisation is ACTIVE for this app (bad for reminders). */
    fun isOptimized(context: Context): Boolean {
        val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
        return !pm.isIgnoringBatteryOptimizations(context.packageName)
    }

    /**
     * Returns an intent that opens the system battery optimisation settings.
     * On Android 6+ this opens the direct exemption screen; older APIs open
     * generic battery settings.
     */
    fun buildSettingsIntent(context: Context): Intent {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Intent(
                Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
                Uri.parse("package:${context.packageName}")
            )
        } else {
            Intent(Settings.ACTION_BATTERY_SAVER_SETTINGS)
        }
    }

    /** Returns an intent that opens the generic battery settings page. */
    fun buildGenericSettingsIntent(): Intent =
        Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
}

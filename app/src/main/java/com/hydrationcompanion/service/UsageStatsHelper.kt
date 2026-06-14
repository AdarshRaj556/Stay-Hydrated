package com.hydrationcompanion.service

import android.app.AppOpsManager
import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context
import android.os.Process

object UsageStatsHelper {

    // Launchers and system packages that are not user-opened trigger apps
    private val SKIP_PACKAGES = setOf(
        "android",
        "com.android.systemui",
        "com.android.launcher",
        "com.android.launcher2",
        "com.android.launcher3",
        "com.google.android.apps.nexuslauncher",
        "com.oppo.launcher",
        "com.coloros.launcher",
        "com.coloros.startingwindow",
        "com.oneplus.launcher",
        "com.sec.android.app.launcher",
        "com.miui.home",
        "com.huawei.android.launcher",
        "com.vivo.launcher",
        "com.android.keyguard",
        "com.android.settings"
    )

    fun hasUsageAccessPermission(context: Context): Boolean {
        val appOps = context.getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager
        val mode = appOps.unsafeCheckOpNoThrow(
            AppOpsManager.OPSTR_GET_USAGE_STATS,
            Process.myUid(),
            context.packageName
        )
        return mode == AppOpsManager.MODE_ALLOWED
    }

    /**
     * Returns the most recently resumed package from [triggerPackages] within [windowMs].
     * Ignores all other apps — so opening Chrome after WhatsApp won't hide WhatsApp.
     * Returns null if none found or Usage Access not granted.
     */
    fun getMostRecentTriggerApp(
        context: Context,
        triggerPackages: Set<String>,
        windowMs: Long = 15 * 60_000L
    ): String? {
        if (!hasUsageAccessPermission(context)) return null
        if (triggerPackages.isEmpty()) return null

        val usm = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
        val endTime = System.currentTimeMillis()
        val startTime = endTime - windowMs

        val events = usm.queryEvents(startTime, endTime)
        val event = UsageEvents.Event()
        var lastTriggerApp: String? = null

        while (events.hasNextEvent()) {
            events.getNextEvent(event)
            if (event.eventType == UsageEvents.Event.ACTIVITY_RESUMED &&
                event.packageName in triggerPackages) {
                lastTriggerApp = event.packageName
            }
        }
        return lastTriggerApp
    }
}

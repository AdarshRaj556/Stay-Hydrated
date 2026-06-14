package com.hydrationcompanion.service

import android.app.NotificationManager
import android.content.Context
import android.os.BatteryManager
import android.os.PowerManager
import android.telephony.TelephonyManager

object DeviceStateHelper {

    fun isScreenOff(context: Context): Boolean {
        val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
        return !pm.isInteractive
    }

    fun isDndActive(context: Context): Boolean {
        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        return nm.currentInterruptionFilter != NotificationManager.INTERRUPTION_FILTER_ALL
    }

    fun isBatteryLow(context: Context, threshold: Int = 15): Boolean {
        val bm = context.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        val level = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)
        return level in 0 until threshold
    }

    fun isInPhoneCall(context: Context): Boolean {
        return try {
            val tm = context.getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
            tm.callState != TelephonyManager.CALL_STATE_IDLE
        } catch (_: SecurityException) {
            false
        }
    }

    fun shouldSkipReminder(context: Context): Boolean {
        return isScreenOff(context) ||
               isDndActive(context) ||
               isBatteryLow(context) ||
               isInPhoneCall(context)
    }
}

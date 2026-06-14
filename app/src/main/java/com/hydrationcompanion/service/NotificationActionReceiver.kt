package com.hydrationcompanion.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.hydrationcompanion.MainActivity
import com.hydrationcompanion.data.repository.SettingsRepository
import com.hydrationcompanion.data.repository.WaterRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class NotificationActionReceiver : BroadcastReceiver() {

    @Inject lateinit var waterRepository: WaterRepository
    @Inject lateinit var settingsRepository: SettingsRepository
    @Inject lateinit var notificationHelper: NotificationHelper
    @Inject lateinit var pendingLogEvent: PendingLogEvent

    override fun onReceive(context: Context, intent: Intent) {
        val now = System.currentTimeMillis()

        when (intent.action) {
            NotificationHelper.ACTION_JUST_NOW -> {
                pendingLogEvent.post(now)
                CoroutineScope(Dispatchers.IO).launch {
                    settingsRepository.recordReminderAction("JUST_NOW")
                }
                openApp(context)
            }
            NotificationHelper.ACTION_30_MIN_AGO -> {
                pendingLogEvent.post(now - 30 * 60_000L)
                CoroutineScope(Dispatchers.IO).launch {
                    settingsRepository.recordReminderAction("30_MIN_AGO")
                }
                openApp(context)
            }
            NotificationHelper.ACTION_1_HOUR_AGO -> {
                pendingLogEvent.post(now - 60 * 60_000L)
                CoroutineScope(Dispatchers.IO).launch {
                    settingsRepository.recordReminderAction("1_HOUR_AGO")
                }
                openApp(context)
            }
            NotificationHelper.ACTION_IGNORE -> {
                CoroutineScope(Dispatchers.IO).launch {
                    settingsRepository.recordReminderAction("IGNORE")
                }
            }
        }
        notificationHelper.dismiss()
    }

    private fun openApp(context: Context) {
        val launch = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        context.startActivity(launch)
    }
}

package com.hydrationcompanion.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.hydrationcompanion.MainActivity
import com.hydrationcompanion.R
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        const val CHANNEL_ID = "hydration_reminders"
        const val TRIGGER_CHANNEL_ID = "hydration_trigger"
        const val NOTIFICATION_ID = 1001

        const val ACTION_JUST_NOW = "com.hydrationcompanion.ACTION_JUST_NOW"
        const val ACTION_30_MIN_AGO = "com.hydrationcompanion.ACTION_30_MIN_AGO"
        const val ACTION_1_HOUR_AGO = "com.hydrationcompanion.ACTION_1_HOUR_AGO"
        const val ACTION_IGNORE = "com.hydrationcompanion.ACTION_IGNORE"
    }

    fun createChannel(sound: Boolean, vibration: Boolean) {
        val importance = NotificationManager.IMPORTANCE_LOW
        val channel = NotificationChannel(
            CHANNEL_ID,
            context.getString(R.string.notification_channel_name),
            importance
        ).apply {
            description = context.getString(R.string.notification_channel_desc)
            setSound(null, null)
            enableVibration(vibration)
        }
        val nm = context.getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(channel)
    }

    fun showHydrationReminder(
        lastDrinkMinutesAgo: Long,
        motivationalMessage: String,
        sound: Boolean,
        vibration: Boolean
    ) {
        createChannel(sound, vibration)

        val hours = lastDrinkMinutesAgo / 60
        val minutes = lastDrinkMinutesAgo % 60
        val timeText = when {
            hours > 0 -> "Last logged water: ${hours}h ${minutes}m ago"
            else -> "Last logged water: ${minutes}m ago"
        }

        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val openAppPending = PendingIntent.getActivity(
            context, 0, openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(context.getString(R.string.notification_title))
            .setContentText(timeText)
            .setStyle(NotificationCompat.BigTextStyle()
                .bigText("$timeText\n\n$motivationalMessage"))
            .setContentIntent(openAppPending)
            .setAutoCancel(true)
            .setSilent(!sound)
            .addAction(buildAction(R.string.action_just_now, ACTION_JUST_NOW, 0))
            .addAction(buildAction(R.string.action_30_min_ago, ACTION_30_MIN_AGO, 1))
            .addAction(buildAction(R.string.action_1_hour_ago, ACTION_1_HOUR_AGO, 2))
            .addAction(buildAction(R.string.action_ignore, ACTION_IGNORE, 3))
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()

        try {
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
        } catch (_: SecurityException) {
            // POST_NOTIFICATIONS not granted yet
        }
    }

    fun showTriggerAppReminder(
        lastDrinkMinutesAgo: Long,
        sound: Boolean,
        vibration: Boolean
    ) {
        val nm = context.getSystemService(NotificationManager::class.java)
        val ch = NotificationChannel(
            TRIGGER_CHANNEL_ID,
            "App-triggered Reminders",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Reminders when you open social/entertainment apps"
            enableVibration(vibration)
            if (!sound) setSound(null, null)
        }
        nm.createNotificationChannel(ch)

        val hours = lastDrinkMinutesAgo / 60
        val minutes = lastDrinkMinutesAgo % 60
        val timeText = when {
            lastDrinkMinutesAgo >= 999L -> "You haven't logged any water today."
            hours > 0 -> "You haven't had water in ${hours}h ${minutes}m."
            else -> "You haven't had water in ${minutes}m."
        }

        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val openAppPending = PendingIntent.getActivity(
            context, 0, openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, TRIGGER_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Time to drink water! 💧")
            .setContentText(timeText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(timeText))
            .setContentIntent(openAppPending)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .addAction(buildAction(R.string.action_just_now,   ACTION_JUST_NOW,   0))
            .addAction(buildAction(R.string.action_30_min_ago, ACTION_30_MIN_AGO, 1))
            .addAction(buildAction(R.string.action_1_hour_ago, ACTION_1_HOUR_AGO, 2))
            .addAction(buildAction(R.string.action_ignore,     ACTION_IGNORE,     3))
            .build()

        try {
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
        } catch (_: SecurityException) { }
    }

    fun dismiss() {
        NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID)
    }

    private fun buildAction(labelRes: Int, action: String, requestCode: Int): NotificationCompat.Action {
        val intent = Intent(context, NotificationActionReceiver::class.java).apply {
            this.action = action
        }
        val pending = PendingIntent.getBroadcast(
            context, requestCode, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Action(0, context.getString(labelRes), pending)
    }
}

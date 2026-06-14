package com.hydrationcompanion.ui.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.hydrationcompanion.MainActivity
import com.hydrationcompanion.R
import com.hydrationcompanion.data.db.HydrationDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Calendar

/**
 * Resizable home-screen widget that shows today's intake progress
 * and allows quick logging via +100 / +250 / +500 ml buttons.
 *
 * Data is read directly from the Room database on a background coroutine so
 * the widget never blocks the main thread.
 */
class HydrationWidget : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        updateAllWidgets(context, appWidgetManager, appWidgetIds)
    }

    companion object {

        fun updateAllWidgets(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetIds: IntArray
        ) {
            CoroutineScope(Dispatchers.IO).launch {
                val db = HydrationDatabase::class.java.let {
                    androidx.room.Room.databaseBuilder(context, HydrationDatabase::class.java, "hydration.db")
                        .fallbackToDestructiveMigration()
                        .build()
                }

                val cal = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0);      set(Calendar.MILLISECOND, 0)
                }
                val startOfDay = cal.timeInMillis
                val todayTotal = db.waterEntryDao().getTotalInRange(startOfDay, System.currentTimeMillis()) ?: 0
                val settings = db.appSettingsDao().get()
                val goalMl = settings?.dailyGoalMl ?: 2500
                db.close()

                val views = buildRemoteViews(context, todayTotal, goalMl)
                appWidgetIds.forEach { id ->
                    appWidgetManager.updateAppWidget(id, views)
                }
            }
        }

        private fun buildRemoteViews(context: Context, todayMl: Int, goalMl: Int): RemoteViews {
            val views = RemoteViews(context.packageName, R.layout.widget_hydration)

            val percent = ((todayMl.toFloat() / goalMl) * 100).toInt().coerceAtMost(100)
            views.setTextViewText(R.id.widget_intake, "${formatMl(todayMl)} / ${formatMl(goalMl)}")
            views.setTextViewText(R.id.widget_percent, "$percent%")
            views.setProgressBar(R.id.widget_progress, 100, percent, false)

            // Open app on title tap
            val openIntent = Intent(context, MainActivity::class.java)
            val openPending = PendingIntent.getActivity(
                context, 0, openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_title, openPending)

            // Quick-log buttons
            views.setOnClickPendingIntent(R.id.widget_btn_100, logPending(context, 100, 10))
            views.setOnClickPendingIntent(R.id.widget_btn_250, logPending(context, 250, 11))
            views.setOnClickPendingIntent(R.id.widget_btn_500, logPending(context, 500, 12))

            return views
        }

        private fun logPending(context: Context, amountMl: Int, requestCode: Int): PendingIntent {
            val intent = Intent(context, WidgetActionReceiver::class.java).apply {
                action = WidgetActionReceiver.ACTION_LOG
                putExtra(WidgetActionReceiver.EXTRA_AMOUNT_ML, amountMl)
            }
            return PendingIntent.getBroadcast(
                context, requestCode, intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        }

        private fun formatMl(ml: Int): String =
            if (ml >= 1000) "${"%.1f".format(ml / 1000f)}L" else "${ml}ml"
    }
}

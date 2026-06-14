package com.hydrationcompanion.ui.widget

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.appwidget.AppWidgetManager
import com.hydrationcompanion.data.repository.WaterRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Handles quick-log taps from the home screen widget. */
@AndroidEntryPoint
class WidgetActionReceiver : BroadcastReceiver() {

    @Inject lateinit var waterRepository: WaterRepository

    override fun onReceive(context: Context, intent: Intent) {
        val amountMl = intent.getIntExtra(EXTRA_AMOUNT_ML, 0)
        if (amountMl <= 0) return

        CoroutineScope(Dispatchers.IO).launch {
            waterRepository.logWater(amountMl)
            // Trigger a widget refresh so the new total is shown immediately
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val widgetIds = appWidgetManager.getAppWidgetIds(
                android.content.ComponentName(context, HydrationWidget::class.java)
            )
            HydrationWidget.updateAllWidgets(context, appWidgetManager, widgetIds)
        }
    }

    companion object {
        const val ACTION_LOG = "com.hydrationcompanion.WIDGET_LOG"
        const val EXTRA_AMOUNT_ML = "extra_amount_ml"
    }
}

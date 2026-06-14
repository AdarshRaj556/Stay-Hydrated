package com.hydrationcompanion.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.hydrationcompanion.ui.theme.ProgressTrack
import com.hydrationcompanion.ui.theme.WaterBlue
import com.hydrationcompanion.ui.theme.GoalGreen

@Composable
fun BarChart(
    data: List<Pair<String, Int>>,
    goalMl: Int,
    modifier: Modifier = Modifier
) {
    if (data.isEmpty()) return

    val maxValue = maxOf(data.maxOf { it.second }, goalMl).toFloat()

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp)
    ) {
        val barCount = data.size
        val totalWidth = size.width
        val totalHeight = size.height
        val barWidth = (totalWidth / barCount) * 0.6f
        val gap = (totalWidth / barCount) * 0.4f

        data.forEachIndexed { index, (_, value) ->
            val barHeight = if (maxValue > 0) (value / maxValue) * totalHeight else 0f
            val x = index * (barWidth + gap) + gap / 2
            val y = totalHeight - barHeight
            val barColor = if (value >= goalMl) GoalGreen else WaterBlue

            // Background bar
            drawRoundRect(
                color = ProgressTrack,
                topLeft = Offset(x, 0f),
                size = Size(barWidth, totalHeight),
                cornerRadius = CornerRadius(8.dp.toPx())
            )

            // Value bar
            if (barHeight > 0f) {
                drawRoundRect(
                    color = barColor,
                    topLeft = Offset(x, y),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(8.dp.toPx())
                )
            }
        }
    }
}

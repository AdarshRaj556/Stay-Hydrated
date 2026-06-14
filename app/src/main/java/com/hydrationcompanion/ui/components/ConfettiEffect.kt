package com.hydrationcompanion.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

private data class Particle(
    val x: Float,
    val startY: Float,
    val color: Color,
    val radius: Float,
    val speedFactor: Float,
    val waveFactor: Float
)

private val CONFETTI_COLORS = listOf(
    Color(0xFF4FC3F7), Color(0xFF81D4FA), Color(0xFF0288D1),
    Color(0xFF4CAF50), Color(0xFFFF7043), Color(0xFFFFD54F),
    Color(0xFFCE93D8), Color(0xFFEF9A9A)
)

/**
 * Canvas-based confetti burst displayed when the user reaches their daily goal.
 * The animation runs for [durationMs] milliseconds and then [onFinish] is called.
 *
 * Usage: overlay this composable with `Box(Modifier.fillMaxSize())` and show it
 * conditionally when [active] = true.
 */
@Composable
fun ConfettiEffect(
    active: Boolean,
    durationMs: Int = 2800,
    onFinish: () -> Unit = {}
) {
    if (!active) return

    val particles = remember {
        List(60) {
            Particle(
                x = Random.nextFloat(),
                startY = Random.nextFloat() * 0.3f,
                color = CONFETTI_COLORS.random(),
                radius = Random.nextFloat() * 8f + 4f,
                speedFactor = Random.nextFloat() * 0.5f + 0.5f,
                waveFactor = Random.nextFloat() * 2f - 1f
            )
        }
    }

    val progress = remember { Animatable(0f) }

    LaunchedEffect(active) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMs, easing = LinearEasing)
        )
        onFinish()
    }

    val p = progress.value

    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        particles.forEach { particle ->
            val elapsed = (p * particle.speedFactor).coerceIn(0f, 1f)
            val cx = particle.x * w + sin(elapsed * 10f + particle.waveFactor) * 30f
            val cy = particle.startY * h + elapsed * h * 1.2f
            val alpha = (1f - elapsed * 1.5f).coerceIn(0f, 1f)

            drawCircle(
                color = particle.color.copy(alpha = alpha),
                radius = particle.radius * (1f - elapsed * 0.4f),
                center = Offset(cx, cy)
            )
        }
    }
}

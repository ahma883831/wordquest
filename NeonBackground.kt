package com.ahmad.wordquest.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.ahmad.wordquest.ui.theme.DeepSpace
import com.ahmad.wordquest.ui.theme.MidnightNavy
import com.ahmad.wordquest.ui.theme.NeonCyan
import com.ahmad.wordquest.ui.theme.NeonMagenta
import com.ahmad.wordquest.ui.theme.NeonPurple
import kotlin.math.sin
import kotlin.random.Random

private data class Particle(
    val startX: Float,
    val speed: Float,
    val radius: Float,
    val color: Color,
    val phase: Float,
    val swayAmount: Float
)

/**
 * Full-screen dark gradient background with slowly drifting glowing particles.
 * This is the app's signature ambient effect - wrap every screen's content in it.
 */
@Composable
fun NeonBackground(content: @Composable () -> Unit) {
    val particles = remember {
        List(24) {
            Particle(
                startX = Random.nextFloat(),
                speed = 0.08f + Random.nextFloat() * 0.18f,
                radius = 4f + Random.nextFloat() * 10f,
                color = listOf(NeonCyan, NeonMagenta, NeonPurple).random(),
                phase = Random.nextFloat(),
                swayAmount = 15f + Random.nextFloat() * 25f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "bgTime")
    val time by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 24000, easing = LinearEasing)
        ),
        label = "time"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(MidnightNavy, DeepSpace)))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            particles.forEach { p ->
                val progress = ((time + p.phase * 4f) * p.speed) % 1f
                val y = size.height * (1f - progress)
                val x = size.width * p.startX +
                    sin((progress + p.phase) * 2 * Math.PI).toFloat() * p.swayAmount
                val fade = if (progress < 0.1f) progress / 0.1f
                    else if (progress > 0.9f) (1f - progress) / 0.1f
                    else 1f
                drawCircle(
                    color = p.color.copy(alpha = 0.55f * fade),
                    radius = p.radius,
                    center = Offset(x, y)
                )
                drawCircle(
                    color = p.color.copy(alpha = 0.15f * fade),
                    radius = p.radius * 2.5f,
                    center = Offset(x, y)
                )
            }
        }
        content()
    }
}

package com.jarvis.topper.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.jarvis.topper.ui.theme.JarvisCyan

@Composable
fun RotatingRing(modifier: Modifier = Modifier, size: Dp = 120.dp, durationMillis: Int = 4_000) {
    val transition = rememberInfiniteTransition(label = "ring")
    val angle = transition.animateFloat(
        0f, 360f,
        infiniteRepeatable(tween(durationMillis, easing = LinearEasing), RepeatMode.Restart),
        label = "ringAngle"
    )
    Canvas(modifier.size(size)) {
        drawArc(
            color = JarvisCyan,
            startAngle = angle.value,
            sweepAngle = 285f,
            useCenter = false,
            style = Stroke(width = 2.dp.toPx())
        )
    }
}

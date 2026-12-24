package com.jarvis.topper.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisPurple

@Composable
fun JarvisOrb(
    size: Dp = 80.dp,
    modifier: Modifier = Modifier,
    isActive: Boolean = true
) {
    val transition = rememberInfiniteTransition(label = "jarvisOrb")
    val scale = transition.animateFloat(
        initialValue = 1f,
        targetValue = if (isActive) 1.1f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(if (isActive) 2_000 else 3_500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "orbScale"
    )
    Box(modifier = modifier.size(size).scale(scale.value)) {
        Canvas(Modifier.matchParentSize()) {
            val center = Offset(this.size.width / 2, this.size.height / 2)
            val radius = this.size.minDimension / 2
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(JarvisCyan.copy(alpha = 0.8f), JarvisCyan.copy(alpha = 0.2f), Color.Transparent),
                    center = center,
                    radius = radius
                ),
                radius = radius
            )
            drawCircle(JarvisCyan.copy(alpha = 0.75f), radius * 0.78f, center, style = Stroke(2.dp.toPx()))
            drawCircle(JarvisPurple.copy(alpha = 0.85f), radius * 0.57f, center, style = Stroke(1.5.dp.toPx()))
        }
    }
}

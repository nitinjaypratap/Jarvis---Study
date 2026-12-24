package com.jarvis.topper.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisPurple
import com.jarvis.topper.ui.theme.JarvisSurfaceLight

@Composable
fun XpProgressIndicator(currentXp: Int, xpToNextLevel: Int, modifier: Modifier = Modifier, size: Dp = 64.dp) {
    val progress = if (xpToNextLevel > 0) (currentXp.toFloat() / xpToNextLevel).coerceIn(0f, 1f) else 0f
    Box(modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(size)) {
            val inset = 4.dp.toPx()
            val diameter = this.size.minDimension - inset * 2
            drawArc(JarvisSurfaceLight, -90f, 360f, false, topLeft = androidx.compose.ui.geometry.Offset(inset, inset), size = androidx.compose.ui.geometry.Size(diameter, diameter), style = Stroke(5.dp.toPx()))
            drawArc(Brush.sweepGradient(listOf(JarvisCyan, JarvisPurple)), -90f, 360f * progress, false, topLeft = androidx.compose.ui.geometry.Offset(inset, inset), size = androidx.compose.ui.geometry.Size(diameter, diameter), style = Stroke(5.dp.toPx()))
        }
        Text("$currentXp", fontSize = 11.sp)
    }
}

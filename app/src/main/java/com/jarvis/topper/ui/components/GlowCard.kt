package com.jarvis.topper.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.jarvis.topper.ui.theme.JarvisCardBg
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisPurple

@Composable
fun GlowCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    glow: Boolean = false,
    borderBrush: Brush = Brush.linearGradient(
        listOf(JarvisCyan.copy(alpha = 0.5f), JarvisPurple.copy(alpha = 0.5f))
    ),
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    val clickableModifier = if (onClick == null) Modifier else Modifier.clickable(onClick = onClick)
    Column(
        modifier
            .then(if (glow) Modifier.shadow(12.dp, shape, ambientColor = JarvisCyan.copy(alpha = 0.18f), spotColor = JarvisCyan.copy(alpha = 0.18f)) else Modifier)
            .then(clickableModifier)
            .background(JarvisCardBg, shape)
            .border(BorderStroke(1.dp, borderBrush), shape)
            .padding(16.dp),
        content = content
    )
}

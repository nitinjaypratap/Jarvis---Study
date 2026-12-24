package com.jarvis.topper.ui.screens.welcome

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.jarvis.topper.ui.components.GlowCard
import com.jarvis.topper.ui.components.GradientButton
import com.jarvis.topper.ui.components.JarvisOrb
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisDarkBg
import com.jarvis.topper.ui.theme.JarvisPurple
import com.jarvis.topper.ui.theme.JarvisTextPrimary
import com.jarvis.topper.ui.theme.JarvisTextSecondary
import kotlinx.coroutines.delay

@Composable
fun WelcomeScreen(onBegin: () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }
    Column(
        Modifier.fillMaxSize().background(
            Brush.radialGradient(listOf(JarvisPurple.copy(alpha = 0.16f), JarvisDarkBg))
        ).padding(horizontal = 20.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        AnimatedVisibility(visible, enter = fadeIn(tween(300))) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                JarvisOrb(size = 120.dp, isActive = true)
                Text("Welcome to", color = JarvisTextSecondary, style = MaterialTheme.typography.bodyLarge)
                Text("PHOENIX ACADEMY", color = JarvisCyan, style = MaterialTheme.typography.headlineLarge, textAlign = TextAlign.Center)
            }
        }
        AnimatedVisibility(visible, enter = fadeIn(tween(600))) {
            GlowCard(Modifier.fillMaxWidth()) {
                Text(
                    "Every legend begins somewhere, Commander. Your journey to academic mastery starts today. JARVIS will be your mentor and strategist.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = JarvisTextPrimary,
                    textAlign = TextAlign.Center
                )
            }
        }
        AnimatedVisibility(visible, enter = fadeIn(tween(900))) {
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf("🧠" to ("AI Teacher" to "Learn anything"), "⚔️" to ("Battle Mode" to "Test your skills"), "🏆" to ("Hero Journey" to "Level up daily")).forEach { (icon, text) ->
                    GlowCard(Modifier.size(width = 112.dp, height = 112.dp)) {
                        Text(icon, style = MaterialTheme.typography.titleLarge)
                        Text(text.first, color = JarvisCyan, style = MaterialTheme.typography.labelLarge)
                        Text(text.second, color = JarvisTextSecondary, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
        AnimatedVisibility(visible, enter = fadeIn(tween(1_200))) {
            GradientButton("BEGIN YOUR JOURNEY", onBegin)
        }
    }
}

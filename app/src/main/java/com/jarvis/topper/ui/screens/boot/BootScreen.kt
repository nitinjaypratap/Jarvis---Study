package com.jarvis.topper.ui.screens.boot

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jarvis.topper.ui.components.GradientButton
import com.jarvis.topper.ui.components.TypewriterText
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisDarkBg
import com.jarvis.topper.ui.theme.JarvisPurple
import com.jarvis.topper.ui.theme.JarvisRed
import kotlinx.coroutines.delay

@Composable
fun BootScreen(
    onContinue: (hasProfile: Boolean) -> Unit,
    viewModel: BootViewModel = hiltViewModel()
) {
    var showActions by remember { mutableStateOf(false) }
    var showSubtitle by remember { mutableStateOf(false) }
    val state by viewModel.state.collectAsState()
    LaunchedEffect(Unit) {
        delay(2_400)
        showSubtitle = true
        delay(1_100)
        showActions = true
    }
    val transition = rememberInfiniteTransition(label = "reactor")
    val outerRotation by transition.animateFloat(0f, 360f, infiniteRepeatable(tween(4_000, easing = LinearEasing), RepeatMode.Restart), label = "outer")
    val middleRotation by transition.animateFloat(360f, 0f, infiniteRepeatable(tween(3_000, easing = LinearEasing), RepeatMode.Restart), label = "middle")
    val coreScale by transition.animateFloat(0.8f, 1.2f, infiniteRepeatable(tween(1_000), RepeatMode.Reverse), label = "core")
    val haptics = LocalHapticFeedback.current

    Column(
        Modifier.fillMaxSize().background(JarvisDarkBg),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(Modifier.size(220.dp), contentAlignment = Alignment.Center) {
            Canvas(Modifier.size(210.dp)) {
                drawCircle(JarvisCyan.copy(alpha = 0.2f), radius = size.minDimension * 0.46f, style = Stroke(1.dp.toPx()))
                drawArc(JarvisCyan, outerRotation, 285f, false, style = Stroke(2.dp.toPx()))
                drawArc(JarvisPurple, middleRotation, 245f, false, style = Stroke(3.dp.toPx()), topLeft = androidx.compose.ui.geometry.Offset(size.width * 0.15f, size.height * 0.15f), size = androidx.compose.ui.geometry.Size(size.width * 0.7f, size.height * 0.7f))
            }
            Canvas(Modifier.size(90.dp).scale(coreScale)) {
                drawCircle(JarvisCyan.copy(alpha = 0.25f), radius = size.minDimension / 2)
                drawCircle(JarvisCyan, radius = size.minDimension * 0.3f)
            }
        }
        Spacer(Modifier.height(22.dp))
        TypewriterText(
            "J.A.R.V.I.S",
            style = MaterialTheme.typography.displayLarge.copy(color = JarvisCyan, fontSize = 32.sp)
        )
        Spacer(Modifier.height(8.dp))
        androidx.compose.animation.AnimatedVisibility(showSubtitle, enter = fadeIn(tween(500))) {
            Text("PROJECT TOPPER 2.0", color = JarvisPurple, style = MaterialTheme.typography.labelLarge)
        }
        Spacer(Modifier.height(42.dp))
        AnimatedVisibility(showActions, enter = fadeIn(tween(500))) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                state.error?.let { Text(it, color = JarvisRed, fontSize = 12.sp) }
                GradientButton(if (state.isCheckingProfile) "CHECKING PROFILE..." else "ENTER ACADEMY", {
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    viewModel.continueToAcademy(onContinue)
                }, enabled = !state.isCheckingProfile)
                androidx.compose.material3.TextButton(
                    onClick = { viewModel.continueToAcademy(onContinue) },
                    enabled = !state.isCheckingProfile
                ) {
                    Text("Skip", color = Color.Gray, fontSize = 12.sp)
                }
            }
        }
    }
}

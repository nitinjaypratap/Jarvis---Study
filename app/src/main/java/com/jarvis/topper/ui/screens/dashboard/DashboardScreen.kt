package com.jarvis.topper.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jarvis.topper.ui.components.GlowCard
import com.jarvis.topper.ui.components.GradientButton
import com.jarvis.topper.ui.theme.JarvisCardBg
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisDarkBg
import com.jarvis.topper.ui.theme.JarvisGreen
import com.jarvis.topper.ui.theme.JarvisOrange
import com.jarvis.topper.ui.theme.JarvisPurple
import com.jarvis.topper.ui.theme.JarvisSurfaceLight
import com.jarvis.topper.ui.theme.JarvisTextPrimary
import com.jarvis.topper.ui.theme.JarvisTextSecondary

@Composable
fun DashboardScreen(
    onOpenMissions: () -> Unit,
    onOpenJarvis: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val student by viewModel.student.collectAsState()
    val nextLevelXp = 100
    val currentLevel = student?.currentLevel ?: 1
    val xpThisLevel = ((student?.totalXp ?: 0) - ((currentLevel - 1) * nextLevelXp)).coerceAtLeast(0)
    val progress = (xpThisLevel / nextLevelXp.toFloat()).coerceIn(0f, 1f)
    val greeting = when (java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)) {
        in 5..11 -> "Good Morning"
        in 12..16 -> "Good Afternoon"
        else -> "Good Evening"
    }
    Column(
        Modifier.fillMaxSize().background(JarvisDarkBg).verticalScroll(rememberScrollState()).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("✦", Modifier.clip(CircleShape).background(JarvisCyan.copy(alpha = .15f)).padding(10.dp), color = JarvisCyan)
            Column(Modifier.padding(start = 12.dp)) {
                Text("$greeting, ${student?.heroName?.ifBlank { student.name } ?: "Commander"}", style = MaterialTheme.typography.titleLarge, color = JarvisTextPrimary)
                Text("Rank: ${student?.currentRank ?: "Recruit"}  |  Level ${student?.currentLevel ?: 1}", style = MaterialTheme.typography.labelSmall, color = JarvisTextSecondary)
            }
        }
        Column {
            Text("$xpThisLevel / $nextLevelXp XP", color = JarvisTextSecondary, style = MaterialTheme.typography.labelSmall)
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().padding(top = 5.dp),
                color = JarvisCyan,
                trackColor = JarvisSurfaceLight
            )
        }
        GlowCard(Modifier.fillMaxWidth(), glow = true) {
            Text("🎯  TODAY'S MAIN MISSION", color = JarvisCyan, style = MaterialTheme.typography.labelLarge)
            Text("Algebra Basics — Linear Equations", Modifier.padding(top = 8.dp), color = JarvisTextPrimary, style = MaterialTheme.typography.titleLarge)
            Row(Modifier.padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Maths", color = JarvisCyan)
                Text("⭐⭐ Easy", color = JarvisOrange)
            }
            Text("25 minutes  •  +50 XP", color = JarvisTextSecondary)
            Spacer(Modifier.height(12.dp))
            GradientButton("START MISSION", onOpenMissions)
        }
        Text("QUICK ACTIONS", color = JarvisPurple, style = MaterialTheme.typography.titleLarge)
        val quickActions = listOf(
            "🤖 Ask JARVIS" to ("Got a doubt?" to onOpenJarvis),
            "🧠 Memory Lab" to ("Revise now" to onOpenMissions),
            "⚔️ Battle Arena" to ("Test yourself" to onOpenMissions),
            "🎯 Focus Mode" to ("Deep study" to onOpenMissions)
        )
        quickActions.chunked(2).forEach { pair ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { (title, action) ->
                    GlowCard(Modifier.weight(1f).clickableCard { action.second() }) {
                        Text(title, color = JarvisCyan, style = MaterialTheme.typography.labelLarge)
                        Text(action.first, color = JarvisTextSecondary, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
        GlowCard(Modifier.fillMaxWidth()) {
            Text("📊  THIS WEEK", color = JarvisCyan, style = MaterialTheme.typography.titleLarge)
            Row(Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                listOf("M", "T", "W", "T", "F", "S", "S").forEachIndexed { index, day ->
                    Text(
                        day,
                        Modifier.clip(CircleShape).background(if (index == java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_WEEK) - 2) JarvisCyan else if (index < 3) JarvisGreen else JarvisSurfaceLight).padding(horizontal = 10.dp, vertical = 7.dp),
                        color = Color.White
                    )
                }
            }
            Text("3/7 days active", color = JarvisTextSecondary)
        }
        if (!student?.examDate.isNullOrBlank()) {
            GlowCard(Modifier.fillMaxWidth()) {
                Text("⚠️ EXAM ALERT", color = JarvisOrange, style = MaterialTheme.typography.titleLarge)
                Text("${student?.examDate} • Exam date set", color = JarvisTextPrimary)
            }
        }
    }
}

private fun Modifier.clickableCard(onClick: () -> Unit): Modifier =
    this.clickable(onClick = onClick)

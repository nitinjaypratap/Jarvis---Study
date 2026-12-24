package com.jarvis.topper.ui.screens.hero

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.border
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jarvis.topper.ui.components.GlowCard
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisDarkBg
import com.jarvis.topper.ui.theme.JarvisGreen
import com.jarvis.topper.ui.theme.JarvisOrange
import com.jarvis.topper.ui.theme.JarvisPurple
import com.jarvis.topper.ui.theme.JarvisTextPrimary
import com.jarvis.topper.ui.theme.JarvisTextSecondary

@Composable
fun HeroProfileScreen(
    onSettings: () -> Unit,
    onPrivacy: () -> Unit,
    viewModel: HeroProfileViewModel = hiltViewModel()
) {
    val student by viewModel.student.collectAsState()
    Column(
        Modifier.fillMaxSize().background(JarvisDarkBg).verticalScroll(rememberScrollState()).padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = (student?.heroName?.ifBlank { student.name } ?: "Commander").uppercase(),
            modifier = Modifier.padding(top = 20.dp).border(
                BorderStroke(3.dp, Brush.linearGradient(listOf(JarvisCyan, JarvisPurple))),
                CircleShape
            ).background(JarvisCyan.copy(alpha = .12f), CircleShape).padding(38.dp),
            color = JarvisCyan,
            style = MaterialTheme.typography.displayLarge
        )
        GlowCard {
            Text("🛡️  ${(student?.currentRank ?: "Recruit").uppercase()}", color = JarvisPurple, style = MaterialTheme.typography.titleLarge)
        }
        Text("Level ${student?.currentLevel ?: 1}", color = JarvisTextPrimary, style = MaterialTheme.typography.headlineMedium)
        val stats = listOf(
            "Total XP" to ((student?.totalXp ?: 0).toString() to JarvisCyan),
            "Missions Done" to ("0" to JarvisGreen),
            "Battle Wins" to ("0" to JarvisPurple),
            "Accuracy" to ("—" to JarvisOrange),
            "Streak" to ("0 days" to JarvisCyan),
            "Memory Score" to ("—" to JarvisGreen)
        )
        stats.chunked(2).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { (label, stat) ->
                    GlowCard(Modifier.weight(1f)) {
                        Text(stat.first, color = stat.second, style = MaterialTheme.typography.headlineMedium)
                        Text(label, color = JarvisTextSecondary, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
        GlowCard(Modifier.fillMaxWidth()) {
            Text("🏆  ACHIEVEMENTS", color = JarvisCyan, style = MaterialTheme.typography.titleLarge)
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(top = 14.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                listOf("🌟" to "First Mission", "⚔️" to "Battle Ready", "🧠" to "Memory Master", "🔒" to "Locked").forEachIndexed { index, badge ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(if (index == 0) badge.first else "🔒", color = if (index == 0) JarvisOrange else JarvisTextSecondary)
                        Text(badge.second, color = JarvisTextSecondary, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
        GlowCard(Modifier.fillMaxWidth()) {
            Text("🧬  ACADEMIC DNA", color = JarvisCyan, style = MaterialTheme.typography.titleLarge)
            listOf(Triple("Maths", 0.4f, JarvisOrange), Triple("Science", .65f, JarvisGreen), Triple("English", .8f, JarvisCyan)).forEach { (subject, value, color) ->
                Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(subject, color = JarvisTextPrimary)
                    Text("${(value * 100).toInt()}%", color = color)
                }
                androidx.compose.material3.LinearProgressIndicator(
                    progress = { value }, modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                    color = color, trackColor = JarvisPurple.copy(alpha = .12f)
                )
            }
            Text("Full analysis coming in a later phase", Modifier.padding(top = 10.dp), color = JarvisTextSecondary, style = MaterialTheme.typography.labelSmall)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
            androidx.compose.material3.TextButton(onClick = onSettings) { Text("⚙️ Settings", color = JarvisCyan) }
            androidx.compose.material3.TextButton(onClick = onPrivacy) { Text("🔒 Privacy", color = JarvisCyan) }
        }
    }
}

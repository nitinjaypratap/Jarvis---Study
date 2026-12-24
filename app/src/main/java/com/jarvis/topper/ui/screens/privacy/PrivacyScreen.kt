package com.jarvis.topper.ui.screens.privacy

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jarvis.topper.ui.components.GlowCard
import com.jarvis.topper.ui.components.GradientButton
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisDarkBg
import com.jarvis.topper.ui.theme.JarvisGreen
import com.jarvis.topper.ui.theme.JarvisOrange
import com.jarvis.topper.ui.theme.JarvisRed
import com.jarvis.topper.ui.theme.JarvisTextPrimary
import com.jarvis.topper.ui.theme.JarvisTextSecondary

@Composable
fun PrivacyScreen(
    onBack: () -> Unit,
    onProfileDeleted: () -> Unit,
    viewModel: PrivacyViewModel = hiltViewModel()
) {
    val student by viewModel.student.collectAsState()
    var showData by remember { mutableStateOf(false) }
    var confirmDeleteProfile by remember { mutableStateOf(false) }
    var confirmDeleteHistory by remember { mutableStateOf(false) }
    Column(
        Modifier.fillMaxSize().background(JarvisDarkBg).verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("🔒 PRIVACY & SAFETY", color = JarvisCyan, style = MaterialTheme.typography.headlineLarge)
        GlowCard(Modifier.fillMaxWidth(), borderBrush = androidx.compose.ui.graphics.Brush.linearGradient(listOf(JarvisGreen, JarvisGreen.copy(alpha = .4f)))) {
            Text("Your data stays on your device.", color = JarvisGreen, style = MaterialTheme.typography.titleLarge)
            Text("Phase 1 stores study profile data locally in the app database. No account or cloud sync is required.", Modifier.padding(top = 6.dp), color = JarvisTextPrimary)
        }
        GlowCard(Modifier.fillMaxWidth()) {
            Text("Data Permissions", color = JarvisCyan, style = MaterialTheme.typography.titleLarge)
            PermissionRow("Camera", "Not used in Phase 1", JarvisTextSecondary)
            PermissionRow("Microphone", "Not used in Phase 1", JarvisTextSecondary)
            PermissionRow("Storage", "Local database only", JarvisGreen)
            PermissionRow("Internet", "Not required for core features", JarvisGreen)
        }
        GlowCard(Modifier.fillMaxWidth()) {
            Text("Your Data", color = JarvisCyan, style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = { showData = true }) { Text("View Stored Data", color = JarvisCyan) }
            TextButton(onClick = { confirmDeleteProfile = true }) { Text("Delete My Profile", color = JarvisRed) }
            TextButton(onClick = { confirmDeleteHistory = true }) { Text("Delete All Study History", color = JarvisOrange) }
        }
        GlowCard(
            Modifier.fillMaxWidth(),
            borderBrush = androidx.compose.ui.graphics.Brush.linearGradient(listOf(JarvisRed, JarvisRed.copy(alpha = .4f)))
        ) {
            Text("⚠️ If you are in danger or need help:", color = JarvisRed, style = MaterialTheme.typography.titleLarge)
            Text("Child Helpline: 1098\nEmergency: 112", Modifier.padding(top = 8.dp), color = JarvisTextPrimary)
        }
        TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("BACK", color = JarvisTextSecondary) }
    }

    if (showData) {
        AlertDialog(
            onDismissRequest = { showData = false },
            title = { Text("Stored on this device") },
            text = {
                Text(
                    student?.let { "Name: ${it.name}\nHero name: ${it.heroName}\nClass: ${it.classLevel}\nBoard: ${it.board}\nSubjects: ${it.subjects}\nXP: ${it.totalXp}" }
                        ?: "No student profile is currently stored."
                )
            },
            confirmButton = { TextButton(onClick = { showData = false }) { Text("Close") } }
        )
    }
    if (confirmDeleteProfile) {
        AlertDialog(
            onDismissRequest = { confirmDeleteProfile = false },
            title = { Text("Delete your profile?") },
            text = { Text("This will permanently delete all your profile data on this device. This cannot be undone.") },
            confirmButton = {
                TextButton(onClick = {
                    confirmDeleteProfile = false
                    viewModel.deleteProfile(onProfileDeleted)
                }) { Text("DELETE", color = JarvisRed) }
            },
            dismissButton = { TextButton(onClick = { confirmDeleteProfile = false }) { Text("Cancel") } }
        )
    }
    if (confirmDeleteHistory) {
        AlertDialog(
            onDismissRequest = { confirmDeleteHistory = false },
            title = { Text("Study history") },
            text = { Text("Phase 1 does not store a separate study history yet. Your student profile will remain unchanged.") },
            confirmButton = { TextButton(onClick = { viewModel.deleteStudyHistory(); confirmDeleteHistory = false }) { Text("OK") } }
        )
    }
}

@Composable
private fun PermissionRow(label: String, status: String, color: androidx.compose.ui.graphics.Color) {
    Row(Modifier.fillMaxWidth().padding(top = 10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = JarvisTextPrimary)
        Text(status, color = color, style = MaterialTheme.typography.labelSmall)
    }
}

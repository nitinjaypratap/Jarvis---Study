package com.jarvis.topper.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jarvis.topper.ui.components.GlowCard
import com.jarvis.topper.ui.components.GradientButton
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisDarkBg
import com.jarvis.topper.ui.theme.JarvisRed
import com.jarvis.topper.ui.theme.JarvisTextPrimary
import com.jarvis.topper.ui.theme.JarvisTextSecondary

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onProfileDeleted: () -> Unit = onBack,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val student by viewModel.student.collectAsState()
    var name by remember(student?.id) { mutableStateOf(student?.name.orEmpty()) }
    var heroName by remember(student?.id) { mutableStateOf(student?.heroName.orEmpty()) }
    var classLevel by remember(student?.id) { mutableStateOf(student?.classLevel.orEmpty()) }
    var board by remember(student?.id) { mutableStateOf(student?.board.orEmpty()) }
    var dailyGoal by remember { mutableFloatStateOf(60f) }
    var soundEnabled by remember { mutableStateOf(true) }
    var animationsEnabled by remember { mutableStateOf(true) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    Column(
        Modifier.fillMaxSize().background(JarvisDarkBg).verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("⚙️ JARVIS SETTINGS", color = JarvisCyan, style = MaterialTheme.typography.headlineLarge)
        GlowCard(Modifier.fillMaxWidth()) {
            Text("Profile", color = JarvisCyan, style = MaterialTheme.typography.titleLarge)
            SettingsInput("Name", name) { name = it }
            SettingsInput("Hero Name", heroName) { heroName = it }
            SettingsDropdown("Class", classLevel, (6..12).map { it.toString() }) { classLevel = it }
            SettingsDropdown("Board", board, listOf("CBSE", "ICSE", "UP Board", "MP Board", "Bihar Board", "Maharashtra Board", "Other")) { board = it }
            GradientButton("SAVE PROFILE", {
                if (name.isNotBlank()) viewModel.saveProfile(name.trim(), heroName.trim(), classLevel, board)
            }, enabled = name.isNotBlank())
        }
        GlowCard(Modifier.fillMaxWidth()) {
            Text("Study Preferences", color = JarvisCyan, style = MaterialTheme.typography.titleLarge)
            SettingsDropdown(
                "Preferred Language",
                student?.preferredLanguage ?: "Hindi",
                listOf("Hindi", "English")
            ) { viewModel.updatePreferredLanguage(it) }
            Text("Daily Study Goal: ${dailyGoal.toInt()} min", color = JarvisTextPrimary)
            Slider(value = dailyGoal, onValueChange = { dailyGoal = it }, valueRange = 30f..240f)
            Text("Notification time: 18:00 (reminders are not enabled yet)", color = JarvisTextSecondary)
            Text("Focus duration: 25 minutes", color = JarvisTextPrimary)
        }
        GlowCard(Modifier.fillMaxWidth()) {
            Text("App", color = JarvisCyan, style = MaterialTheme.typography.titleLarge)
            SettingsSwitch("Animation Quality: High", animationsEnabled) { animationsEnabled = it }
            SettingsSwitch("Sound Effects", soundEnabled) { soundEnabled = it }
            SettingsSwitch("JARVIS Voice (coming later)", false, enabled = false) {}
        }
        GlowCard(Modifier.fillMaxWidth()) {
            Text("Data", color = JarvisCyan, style = MaterialTheme.typography.titleLarge)
            Text("Data export is not available in Phase 1.", color = JarvisTextSecondary)
            TextButton(onClick = {}, enabled = false) { Text("Export Study Data") }
            TextButton(onClick = { showDeleteConfirm = true }) { Text("Clear All Data", color = JarvisRed) }
        }
        TextButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterHorizontally)) {
            Text("BACK", color = JarvisTextSecondary)
        }
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Clear all local data?") },
            text = { Text("This permanently deletes the student profiles stored on this device.") },
            confirmButton = {
                TextButton(onClick = { showDeleteConfirm = false; viewModel.deleteAll(onProfileDeleted) }) {
                    Text("DELETE", color = JarvisRed)
                }
            },
            dismissButton = { TextButton(onClick = { showDeleteConfirm = false }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun SettingsInput(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value, onValueChange, modifier = Modifier.fillMaxWidth(), label = { Text(label) }, singleLine = true
    )
}

@Composable
private fun SettingsDropdown(label: String, value: String, options: List<String>, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Column {
        TextButton(onClick = { expanded = true }) {
            Text("$label: ${value.ifBlank { "Select" }}  ▾", color = JarvisTextPrimary)
        }
        DropdownMenu(expanded, onDismissRequest = { expanded = false }) {
            options.forEach { item ->
                DropdownMenuItem(text = { Text(item) }, onClick = { onSelect(item); expanded = false })
            }
        }
    }
}

@Composable
private fun SettingsSwitch(label: String, checked: Boolean, enabled: Boolean = true, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), color = if (enabled) JarvisTextPrimary else JarvisTextSecondary)
        Switch(checked, onChange, enabled = enabled)
    }
    Divider(color = Color.White.copy(alpha = .08f))
}

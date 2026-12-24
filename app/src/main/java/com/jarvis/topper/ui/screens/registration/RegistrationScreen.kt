package com.jarvis.topper.ui.screens.registration

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jarvis.topper.ui.components.GradientButton
import com.jarvis.topper.ui.theme.JarvisCardBg
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisDarkBg
import com.jarvis.topper.ui.theme.JarvisRed
import com.jarvis.topper.ui.theme.JarvisTextPrimary
import com.jarvis.topper.ui.theme.JarvisTextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RegistrationScreen(
    onProfileCreated: () -> Unit,
    viewModel: RegistrationViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val subjects = listOf("Maths", "Science", "English", "Hindi", "Social Science", "Sanskrit", "Computer")
    Column(
        Modifier.fillMaxSize().backgroundColor(JarvisDarkBg).verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("COMMANDER REGISTRATION", color = JarvisCyan, style = MaterialTheme.typography.headlineLarge)
        Text("Tell JARVIS about yourself", color = JarvisTextSecondary, style = MaterialTheme.typography.bodyMedium)
        RegistrationInput("Your Name", state.name, { value -> viewModel.update { it.copy(name = value.take(30)) } }, "Required")
        if (state.name.isBlank()) Text("Name is required", color = JarvisRed, style = MaterialTheme.typography.labelSmall)
        RegistrationInput("Hero Name", state.heroName, { value -> viewModel.update { it.copy(heroName = value.take(30)) } }, "e.g., Phoenix")
        RegistrationDropdown("Class", state.classLevel, (6..12).map { it.toString() }) { value -> viewModel.update { it.copy(classLevel = value) } }
        if (state.classLevel.isBlank()) Text("Select your class", color = JarvisRed, style = MaterialTheme.typography.labelSmall)
        RegistrationDropdown("Board", state.board, listOf("CBSE", "ICSE", "UP Board", "MP Board", "Bihar Board", "Maharashtra Board", "Other")) { value -> viewModel.update { it.copy(board = value) } }
        if (state.board.isBlank()) Text("Select your board", color = JarvisRed, style = MaterialTheme.typography.labelSmall)
        Text("Subjects", color = JarvisTextSecondary, style = MaterialTheme.typography.labelLarge)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            subjects.forEach { subject ->
                val selected = subject in state.subjects
                AssistChip(
                    onClick = {
                        viewModel.update { current ->
                            current.copy(subjects = if (selected) current.subjects - subject else current.subjects + subject)
                        }
                    },
                    label = { Text(subject) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = if (selected) JarvisCyan.copy(alpha = 0.18f) else JarvisCardBg,
                        labelColor = if (selected) JarvisCyan else JarvisTextPrimary
                    )
                )
            }
        }
        if (state.subjects.isEmpty()) Text("Choose at least one subject", color = JarvisRed, style = MaterialTheme.typography.labelSmall)
        RegistrationDropdown("Preferred Language", state.language, listOf("Hindi", "English")) { value -> viewModel.update { it.copy(language = value) } }
        state.error?.let { Text(it, color = JarvisRed) }
        GradientButton("CREATE PROFILE", { viewModel.createProfile(onProfileCreated) }, enabled = state.isValid && !state.isSaving)
        TextButton(onClick = { viewModel.createGuestProfile(onProfileCreated) }, enabled = !state.isSaving, modifier = Modifier.fillMaxWidth()) {
            Text("SKIP — GUEST MODE", color = JarvisTextSecondary)
        }
    }
}

@Composable
private fun RegistrationInput(label: String, value: String, onValueChange: (String) -> Unit, placeholder: String) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = JarvisCardBg,
            unfocusedContainerColor = JarvisCardBg,
            focusedBorderColor = JarvisCyan,
            unfocusedBorderColor = JarvisTextSecondary,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedLabelColor = JarvisTextSecondary,
            unfocusedLabelColor = JarvisTextSecondary
        )
    )
}

@Composable
private fun RegistrationDropdown(label: String, value: String, options: List<String>, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    androidx.compose.foundation.layout.Box {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            label = { Text(label) },
            readOnly = true,
            trailingIcon = { Text("▾", color = JarvisCyan) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = JarvisCardBg,
                unfocusedContainerColor = JarvisCardBg,
                focusedBorderColor = JarvisCyan,
                unfocusedBorderColor = JarvisTextSecondary,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedLabelColor = JarvisTextSecondary,
                unfocusedLabelColor = JarvisTextSecondary
            )
        )
        androidx.compose.foundation.layout.Box(
            Modifier.matchParentSize().clickable { expanded = true }
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { option ->
                DropdownMenuItem(text = { Text(option) }, onClick = { onSelect(option); expanded = false })
            }
        }
    }
}

private fun Modifier.backgroundColor(color: Color) = this.background(color)

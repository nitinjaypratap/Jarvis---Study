package com.jarvis.topper.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val JarvisColorScheme = darkColorScheme(
    primary = JarvisCyan,
    onPrimary = JarvisDarkBg,
    secondary = JarvisPurple,
    onSecondary = JarvisDarkBg,
    tertiary = JarvisGreen,
    background = JarvisDarkBg,
    onBackground = JarvisTextPrimary,
    surface = JarvisCardBg,
    onSurface = JarvisTextPrimary,
    surfaceVariant = JarvisSurfaceLight,
    onSurfaceVariant = JarvisTextSecondary,
    error = JarvisRed,
    onError = JarvisTextPrimary
)

@Composable
fun JarvisTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = JarvisColorScheme,
        typography = JarvisTypography,
        content = content
    )
}

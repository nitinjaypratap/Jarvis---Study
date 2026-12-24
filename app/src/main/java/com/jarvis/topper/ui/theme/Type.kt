package com.jarvis.topper.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val JarvisTypography = Typography(
    displayLarge = Typography().displayLarge.copy(fontSize = 32.sp, fontWeight = FontWeight.Bold),
    headlineLarge = Typography().headlineLarge.copy(fontSize = 24.sp, fontWeight = FontWeight.Bold),
    headlineMedium = Typography().headlineMedium.copy(fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
    titleLarge = Typography().titleLarge.copy(fontSize = 18.sp, fontWeight = FontWeight.SemiBold),
    bodyLarge = Typography().bodyLarge.copy(fontSize = 16.sp, fontWeight = FontWeight.Normal),
    bodyMedium = Typography().bodyMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Normal),
    labelLarge = Typography().labelLarge.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold),
    labelSmall = Typography().labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.Medium)
)

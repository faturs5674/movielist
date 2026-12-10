package com.fatur.sinemalist.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val CineScopeColors = darkColorScheme(
    primary = Primary,
    background = Background,
    surface = Surface,
    surfaceVariant = SurfaceVariant,
    onPrimary = Background,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun SinemalistTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CineScopeColors,
        content = content
    )
}
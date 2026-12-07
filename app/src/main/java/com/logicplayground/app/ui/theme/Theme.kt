package com.logicplayground.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Warna sementara hasil estimasi dari mockup. Dimutakhirkan di Phase 1.
private val LpBackground = Color(0xFF0B1020)
private val LpSurface = Color(0xFF141A2E)
private val LpPrimary = Color(0xFF5B5FEF)
private val LpOnBackground = Color(0xFFE8EAF2)
private val LpOnSurfaceVariant = Color(0xFF9AA3BC)

private val LogicPlaygroundDarkColors = darkColorScheme(
    primary = LpPrimary,
    onPrimary = Color.White,
    background = LpBackground,
    onBackground = LpOnBackground,
    surface = LpSurface,
    onSurface = LpOnBackground,
    onSurfaceVariant = LpOnSurfaceVariant,
)

@Composable
fun LogicPlaygroundTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LogicPlaygroundDarkColors,
        content = content,
    )
}
package com.logicplayground.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Warna hasil estimasi dari mockup. Tema terang adalah interpretasi yang konsisten
// dengan tema gelap karena mockup hanya menampilkan tema gelap.
private val LogicPlaygroundDarkColors = darkColorScheme(
    primary = Color(0xFF5B5FEF),
    onPrimary = Color.White,
    background = Color(0xFF0A0F1E),
    onBackground = Color(0xFFE8EBF5),
    surface = Color(0xFF131A2D),
    onSurface = Color(0xFFE8EBF5),
    surfaceVariant = Color(0xFF1A2238),
    onSurfaceVariant = Color(0xFF8F9AB8),
    outline = Color(0xFF242D47),
    error = Color(0xFFEF4444),
)

private val LogicPlaygroundLightColors = lightColorScheme(
    primary = Color(0xFF4F52E0),
    onPrimary = Color.White,
    background = Color(0xFFF4F5FB),
    onBackground = Color(0xFF111631),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF111631),
    surfaceVariant = Color(0xFFECEFF8),
    onSurfaceVariant = Color(0xFF5A6382),
    outline = Color(0xFFD5D9EA),
    error = Color(0xFFDC2626),
)

val LocalLpColors = staticCompositionLocalOf { DarkExtraColors }

object LpTheme {
    val colors: LpExtraColors
        @Composable
        @ReadOnlyComposable
        get() = LocalLpColors.current
}

@Composable
fun LogicPlaygroundTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit,
) {
    val scheme = if (darkTheme) LogicPlaygroundDarkColors else LogicPlaygroundLightColors
    val extra = if (darkTheme) DarkExtraColors else LightExtraColors

    CompositionLocalProvider(LocalLpColors provides extra) {
        MaterialTheme(
            colorScheme = scheme,
            typography = LpTypography,
            shapes = LpShapes,
            content = content,
        )
    }
}
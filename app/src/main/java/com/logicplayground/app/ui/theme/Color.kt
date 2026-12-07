package com.logicplayground.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import com.logicplayground.app.domain.model.ModuleAccent

/** Warna semantik di luar ColorScheme Material 3. */
@Immutable
class LpExtraColors(
    val success: Color,
    val danger: Color,
    val warning: Color,
    val info: Color,
    val cardBorder: Color,
    val codeBackground: Color,
    val tipBackground: Color,
    val tipBorder: Color,
    val highlightCard: Color,
    val highlightBorder: Color,
    val canvasDot: Color,
)

internal val DarkExtraColors = LpExtraColors(
    success = Color(0xFF22C55E),
    danger = Color(0xFFEF4444),
    warning = Color(0xFFF59E0B),
    info = Color(0xFF4F8CFF),
    cardBorder = Color(0xFF1F2742),
    codeBackground = Color(0xFF10162B),
    tipBackground = Color(0xFF14203F),
    tipBorder = Color(0xFF2A3A66),
    highlightCard = Color(0xFF1B2550),
    highlightBorder = Color(0xFF2C3A7A),
    canvasDot = Color(0xFF2A3354),
)

internal val LightExtraColors = LpExtraColors(
    success = Color(0xFF16A34A),
    danger = Color(0xFFDC2626),
    warning = Color(0xFFD97706),
    info = Color(0xFF2563EB),
    cardBorder = Color(0xFFDCE0EF),
    codeBackground = Color(0xFFEDF0FA),
    tipBackground = Color(0xFFEAF0FF),
    tipBorder = Color(0xFFC7D4F5),
    highlightCard = Color(0xFFE4E7FF),
    highlightBorder = Color(0xFFC5CAF7),
    canvasDot = Color(0xFFC9CEE4),
)

fun ModuleAccent.accentColor(): Color = when (this) {
    ModuleAccent.Indigo -> Color(0xFF6366F1)
    ModuleAccent.Orange -> Color(0xFFF97316)
    ModuleAccent.Blue -> Color(0xFF3B82F6)
    ModuleAccent.Yellow -> Color(0xFFFACC15)
    ModuleAccent.Teal -> Color(0xFF14B8A6)
    ModuleAccent.Violet -> Color(0xFF8B5CF6)
    ModuleAccent.Gold -> Color(0xFFF59E0B)
    ModuleAccent.Red -> Color(0xFFEF4444)
    ModuleAccent.Green -> Color(0xFF22C55E)
}
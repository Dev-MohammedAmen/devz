package com.mohamed.devz.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/**
 * Syntax-highlighting palette for code surfaces. Kept separate from
 * [ExtendedColors] so the tokenizer can stay UI-framework agnostic.
 *
 * Each variant is tuned so every token stays legible on its matching
 * `codeBackground` (dark palette on dark, light palette on light).
 */
data class SyntaxPalette(
    val keyword: Color,
    val string: Color,
    val comment: Color,
    val function: Color,
    val number: Color,
    val annotation: Color,
    val type: Color,
    val plain: Color,
)

/** Dark code palette: warm keywords, cool calls, nothing saturated. */
internal val DarkSyntaxPalette = SyntaxPalette(
    keyword = Color(0xFFDDB384),
    string = Color(0xFF9CC9A4),
    comment = Color(0xFF7F8B95),
    function = Color(0xFF7FC6D6),
    number = Color(0xFFE2C08F),
    annotation = Color(0xFFC5B5E3),
    type = Color(0xFFA9BCE8),
    plain = Color(0xFFDDE3E8),
)

/** Light code palette — the same roles, dark enough for AA on a near-white surface. */
internal val LightSyntaxPalette = SyntaxPalette(
    keyword = Color(0xFF8A5C24),
    string = Color(0xFF2C7A50),
    comment = Color(0xFF5F6B75),
    function = Color(0xFF17677D),
    number = Color(0xFF8A5C24),
    annotation = Color(0xFF6B4FA0),
    type = Color(0xFF3D55A8),
    plain = Color(0xFF1B2227),
)

/**
 * Semantic colours that Material3's [androidx.compose.material3.ColorScheme] does
 * not model directly (success/warning states, code surfaces, Pro gold).
 *
 * Read via `MaterialTheme`-style accessor: `DevzTheme.extendedColors.success`.
 */
data class ExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
    val info: Color,
    val onInfo: Color,
    val codeBackground: Color,
    val codeBorder: Color,
    val codeText: Color,
    val pro: Color,
    val proContainer: Color,
    val codeSyntax: SyntaxPalette,
    /** Barely-there gradient of primary actions; [onBrand] keeps AA contrast on every stop. */
    val brandGradient: List<Color>,
    val onBrand: Color,
) {
    val brandBrush: Brush get() = Brush.verticalGradient(brandGradient)
}

internal val DarkExtendedColors = ExtendedColors(
    success = Color(0xFF86C5A0),
    onSuccess = Color(0xFF0C2F1C),
    successContainer = Color(0xFF1F4531),
    onSuccessContainer = Color(0xFFCDEBD8),
    warning = Color(0xFFDDB384),
    onWarning = Color(0xFF3A2609),
    warningContainer = Color(0xFF4A3518),
    onWarningContainer = Color(0xFFF6DFC3),
    info = Color(0xFF7FC6D6),
    onInfo = Color(0xFF06212A),
    codeBackground = Color(0xFF0A0E12),
    codeBorder = Color(0xFF252D35),
    codeText = Color(0xFFDDE3E8),
    pro = Color(0xFFDDB384),
    proContainer = Color(0xFF3B2C17),
    codeSyntax = DarkSyntaxPalette,
    brandGradient = listOf(Color(0xFF8ACDDC), Color(0xFF7FC6D6), Color(0xFF74BDCE)),
    onBrand = Color(0xFF06212A),
)

internal val LightExtendedColors = ExtendedColors(
    success = Color(0xFF2C7A50),
    onSuccess = Color(0xFFFFFFFF),
    successContainer = Color(0xFFD3EBDD),
    onSuccessContainer = Color(0xFF0B2A19),
    warning = Color(0xFF8A5C24),
    onWarning = Color(0xFFFFFFFF),
    warningContainer = Color(0xFFF6E3CC),
    onWarningContainer = Color(0xFF2E1B04),
    info = Color(0xFF17677D),
    onInfo = Color(0xFFFFFFFF),
    codeBackground = Color(0xFFF7F9FA),
    codeBorder = Color(0xFFE0E5E9),
    codeText = Color(0xFF1B2227),
    pro = Color(0xFF8A5C24),
    proContainer = Color(0xFFF6E3CC),
    codeSyntax = LightSyntaxPalette,
    brandGradient = listOf(Color(0xFF1B6F86), Color(0xFF17677D), Color(0xFF145E72)),
    onBrand = Color(0xFFFFFFFF),
)

val LocalExtendedColors = staticCompositionLocalOf { DarkExtendedColors }

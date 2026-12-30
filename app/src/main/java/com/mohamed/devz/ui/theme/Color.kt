package com.mohamed.devz.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Palette: neutral ink or paper, one glacier cyan for what matters (primary action,
// selection, links) and one warm sand for distinction (Pro, pinned, the logo cursor).

/**
 * Dark theme — quiet ink surfaces with small, even steps between layers.
 * All foreground/background pairs target WCAG AA (>= 4.5:1 for body text).
 */
internal val DevzDarkColorScheme = darkColorScheme(
    primary = Color(0xFF7FC6D6),
    onPrimary = Color(0xFF06212A),
    primaryContainer = Color(0xFF17343D),
    onPrimaryContainer = Color(0xFFC9ECF2),
    secondary = Color(0xFFA9B8C2),
    onSecondary = Color(0xFF17222A),
    secondaryContainer = Color(0xFF25313A),
    onSecondaryContainer = Color(0xFFD5E0E7),
    tertiary = Color(0xFFDDB384),
    onTertiary = Color(0xFF3A2609),
    tertiaryContainer = Color(0xFF4A3518),
    onTertiaryContainer = Color(0xFFF6DFC3),
    error = Color(0xFFE89B92),
    onError = Color(0xFF4A0F0B),
    errorContainer = Color(0xFF5C2420),
    onErrorContainer = Color(0xFFFBDAD6),
    background = Color(0xFF0D1115),
    onBackground = Color(0xFFE8ECEF),
    surface = Color(0xFF0D1115),
    onSurface = Color(0xFFE8ECEF),
    surfaceVariant = Color(0xFF252E37),
    onSurfaceVariant = Color(0xFF97A3AD),
    surfaceTint = Color(0xFF7FC6D6),
    inverseSurface = Color(0xFFE8ECEF),
    inverseOnSurface = Color(0xFF0D1115),
    inversePrimary = Color(0xFF17677D),
    outline = Color(0xFF84919B),
    outlineVariant = Color(0xFF252D35),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF2B343D),
    surfaceDim = Color(0xFF0D1115),
    surfaceContainerLowest = Color(0xFF090C0F),
    surfaceContainerLow = Color(0xFF11161B),
    surfaceContainer = Color(0xFF141A20),
    surfaceContainerHigh = Color(0xFF1B2229),
    surfaceContainerHighest = Color(0xFF252E37),
)

/**
 * Light theme — white cards on cool paper with the same cyan, deepened to stay
 * AA-compliant.
 */
internal val DevzLightColorScheme = lightColorScheme(
    primary = Color(0xFF17677D),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD8EBF0),
    onPrimaryContainer = Color(0xFF08303B),
    secondary = Color(0xFF4C5C66),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDCE5EA),
    onSecondaryContainer = Color(0xFF1A252C),
    tertiary = Color(0xFF8A5C24),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFF6E3CC),
    onTertiaryContainer = Color(0xFF2E1B04),
    error = Color(0xFFB3433A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF8DEDB),
    onErrorContainer = Color(0xFF410E0A),
    background = Color(0xFFF5F6F7),
    onBackground = Color(0xFF141A1F),
    surface = Color(0xFFF5F6F7),
    onSurface = Color(0xFF141A1F),
    surfaceVariant = Color(0xFFE1E7EB),
    onSurfaceVariant = Color(0xFF56626C),
    surfaceTint = Color(0xFF17677D),
    inverseSurface = Color(0xFF262D33),
    inverseOnSurface = Color(0xFFEEF1F3),
    inversePrimary = Color(0xFF7FC6D6),
    outline = Color(0xFF66737D),
    outlineVariant = Color(0xFFE0E5E9),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFD9DFE3),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFAFBFB),
    surfaceContainer = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFEEF1F3),
    surfaceContainerHighest = Color(0xFFE1E7EB),
)

/**
 * Fixed colours of the devZ mark. They do not follow the theme: the logo tile is ink
 * in light and dark, exactly like the launcher icon.
 */
object DevzBrand {
    val Gradient = listOf(Color(0xFFC9ECF2), Color(0xFF7FC6D6), Color(0xFF4F93A8))
    val TileLight = Color(0xFF1E2830)
    val TileDark = Color(0xFF10161B)
    val TileEdge = Color(0xFF33404A)

    /** Warm like an amber terminal; the one accent against the cool glyph. */
    val Cursor = Color(0xFFE3B989)
}

// ─────────────────────────────────────────────────────────────────────────────
// Legacy palette — kept so not-yet-migrated feature screens keep compiling.
// New code must use MaterialTheme.colorScheme / LocalExtendedColors instead.
// ─────────────────────────────────────────────────────────────────────────────

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val BackgroundDark = Color(0xFF0D1F1F)
val BackgroundCard = Color(0xFF1E2A2A)
val CyanPrimary = Color(0xFF00BCD4)
val TextWhite = Color(0xFFEEEEEE)
val TextSubtle = Color(0xFF7A9A9A)
val DotInactive = Color(0xFF3A3A3A)
val DevzBlack = Color(0xFF1C1B1B)

val DevzCard = Color(0xFF1A2424)
val DevzInput = Color(0xFF0F1A1A)
val TextGray = Color(0xFFB0B0B0)
val LabelGray = Color(0xFF8A9A9A)

val QBg = Color(0xFF0D1115)
val QSurfaceLow = Color(0xFF1C1B1B)
val QSurfaceHigh = Color(0xFF2A2A2A)
val QSurfaceHighest = Color(0xFF353534)
val QSurfaceLowest = Color(0xFF0E0E0E)
val QSurfaceVariant = Color(0xFF353534)
val QOutline = Color(0xFF869396)
val QOutlineVariant = Color(0xFF3C494C)
val QOnSurface = Color(0xFFE5E2E1)
val QOnSurfaceVariant = Color(0xFFBBC9CC)
val QPrimary = Color(0xFF44D8F1)
val QPrimaryContainer = Color(0xFF00BCD4)
val QPrimaryFixed = Color(0xFFA1EFFF)
val QError = Color(0xFFFFB4AB)
val QTertiary = Color(0xFFF19640)
val QTertiaryFixed = Color(0xFFFFDCC2)

package com.mohamed.devz.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// ─────────────────────────────────────────────────────────────────────────────
// Brand primitives — cyan-forward identity used to build both Material3 schemes.
// ─────────────────────────────────────────────────────────────────────────────
private val Cyan050 = Color(0xFFA1EFFF)
private val Cyan200 = Color(0xFF44D8F1)
private val Cyan600 = Color(0xFF00687A)
private val Amber400 = Color(0xFFF19640)
private val Amber700 = Color(0xFF845400)
private val Gold500 = Color(0xFFFFD700)

/**
 * Dark theme — brand cyan on cool ink surfaces. Every container step shares the same
 * blue undertone, so cards read as layers of one material.
 * All foreground/background pairs target WCAG AA (>= 4.5:1 for body text).
 */
internal val DevzDarkColorScheme = darkColorScheme(
    primary = Cyan200,
    onPrimary = Color(0xFF00363E),
    primaryContainer = Color(0xFF0A3A4A),
    onPrimaryContainer = Cyan050,
    secondary = Color(0xFFA9BDC4),
    onSecondary = Color(0xFF14262C),
    secondaryContainer = Color(0xFF14323F),
    onSecondaryContainer = Color(0xFFB9E6F0),
    tertiary = Amber400,
    onTertiary = Color(0xFF472A00),
    tertiaryContainer = Color(0xFF653E00),
    onTertiaryContainer = Color(0xFFFFDCC2),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF080D12),
    onBackground = Color(0xFFE6EDF0),
    surface = Color(0xFF080D12),
    onSurface = Color(0xFFE6EDF0),
    surfaceVariant = Color(0xFF22303C),
    onSurfaceVariant = Color(0xFFA4B5BF),
    surfaceTint = Cyan200,
    inverseSurface = Color(0xFFE6EDF0),
    inverseOnSurface = Color(0xFF080D12),
    inversePrimary = Cyan600,
    outline = Color(0xFF8097A3),
    outlineVariant = Color(0xFF22313D),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF2A3946),
    surfaceDim = Color(0xFF080D12),
    surfaceContainerLowest = Color(0xFF05090C),
    surfaceContainerLow = Color(0xFF0D141A),
    surfaceContainer = Color(0xFF121A22),
    surfaceContainerHigh = Color(0xFF19242E),
    surfaceContainerHighest = Color(0xFF22303C),
)

/**
 * Light theme — white cards on a cool grey canvas with a deep-cyan primary so the brand
 * stays recognisable while every pair stays AA-compliant.
 */
internal val DevzLightColorScheme = lightColorScheme(
    primary = Cyan600,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Cyan050,
    onPrimaryContainer = Color(0xFF001F26),
    secondary = Color(0xFF4A6366),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFCCE8EB),
    onSecondaryContainer = Color(0xFF051F22),
    tertiary = Amber700,
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFDCC2),
    onTertiaryContainer = Color(0xFF2A1800),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFF2F7FA),
    onBackground = Color(0xFF11191C),
    surface = Color(0xFFF2F7FA),
    onSurface = Color(0xFF11191C),
    surfaceVariant = Color(0xFFE0E9EE),
    onSurfaceVariant = Color(0xFF46555B),
    surfaceTint = Cyan600,
    inverseSurface = Color(0xFF2D3132),
    inverseOnSurface = Color(0xFFEFF1F1),
    inversePrimary = Cyan200,
    outline = Color(0xFF6B7A80),
    outlineVariant = Color(0xFFD5E0E6),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFD5DDE0),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF9FBFD),
    surfaceContainer = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFEBF1F5),
    surfaceContainerHighest = Color(0xFFE0E9EE),
)

/**
 * Fixed colours of the devZ mark. They do not follow the theme: the logo tile is ink
 * in light and dark, exactly like the launcher icon.
 */
object DevzBrand {
    val Ice = Color(0xFF8EF3FF)
    val Cyan = Color(0xFF2FD0F0)
    val Azure = Color(0xFF2E7CF6)
    val TileLight = Color(0xFF183A48)
    val TileDark = Color(0xFF081015)
    val Cursor = Color(0xFFF0FDFF)
    val Gradient = listOf(Ice, Cyan, Azure)
}

/** Brand gold, used by Pro affordances. */
val DevzGold: Color = Gold500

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

val QBg = Color(0xFF080D12)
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

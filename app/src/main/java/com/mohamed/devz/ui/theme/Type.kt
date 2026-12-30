package com.mohamed.devz.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.sp
import com.mohamed.devz.R

/** Latin body family — Inter (Regular / Medium / SemiBold / Bold). */
private val InterFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
)

/** Latin display family — Space Grotesk (Regular / Medium / Bold). */
private val SpaceGroteskFamily = FontFamily(
    Font(R.font.space_grotesk_regular, FontWeight.Normal),
    Font(R.font.space_grotesk_medium, FontWeight.Medium),
    Font(R.font.space_grotesk_bold, FontWeight.Bold),
)

/** Arabic family — IBM Plex Sans Arabic (Regular / Medium / SemiBold / Bold). */
private val IbmPlexSansArabicFamily = FontFamily(
    Font(R.font.ibm_plex_sans_arabic_regular, FontWeight.Normal),
    Font(R.font.ibm_plex_sans_arabic_medium, FontWeight.Medium),
    Font(R.font.ibm_plex_sans_arabic_semibold, FontWeight.SemiBold),
    Font(R.font.ibm_plex_sans_arabic_bold, FontWeight.Bold),
)

/**
 * JetBrains Mono, the developer voice of the app: code, tags, handles and counters.
 * Latin only; never use it for translated text.
 */
val DevzMono = FontFamily(
    Font(R.font.jetbrains_mono_regular, FontWeight.Normal),
    Font(R.font.jetbrains_mono_medium, FontWeight.Medium),
    Font(R.font.jetbrains_mono_semibold, FontWeight.SemiBold),
)

/**
 * Builds the full Material3 type scale for the current locale.
 *
 * English uses Space Grotesk for display/title styles and Inter for body/label.
 * Arabic uses IBM Plex Sans Arabic throughout with letter-spacing set to 0,
 * because tracking breaks Arabic connected script.
 *
 * People write in both languages, so every paragraph takes its direction from its own
 * text (keeping `#tags`, `@names` and punctuation in order) while all of them stay on
 * the leading side of the layout, given by [rtl].
 */
fun devzTypography(arabic: Boolean, rtl: Boolean = arabic): Typography {
    val display = if (arabic) IbmPlexSansArabicFamily else SpaceGroteskFamily
    val body = if (arabic) IbmPlexSansArabicFamily else InterFamily
    val tracking: (Float) -> androidx.compose.ui.unit.TextUnit =
        if (arabic) { _ -> 0.sp } else { it -> it.sp }

    val base = TextStyle(
        textDirection = TextDirection.Content,
        textAlign = if (rtl) TextAlign.Right else TextAlign.Left,
    )

    return Typography(
        displayLarge = base.copy(
            fontFamily = display, fontWeight = FontWeight.Bold,
            fontSize = 57.sp, lineHeight = 64.sp, letterSpacing = tracking(-0.25f),
        ),
        displayMedium = base.copy(
            fontFamily = display, fontWeight = FontWeight.Bold,
            fontSize = 45.sp, lineHeight = 52.sp, letterSpacing = tracking(0f),
        ),
        displaySmall = base.copy(
            fontFamily = display, fontWeight = FontWeight.Bold,
            fontSize = 36.sp, lineHeight = 44.sp, letterSpacing = tracking(0f),
        ),
        headlineLarge = base.copy(
            fontFamily = display, fontWeight = FontWeight.Bold,
            fontSize = 32.sp, lineHeight = 40.sp, letterSpacing = tracking(0f),
        ),
        headlineMedium = base.copy(
            fontFamily = display, fontWeight = FontWeight.Bold,
            fontSize = 28.sp, lineHeight = 36.sp, letterSpacing = tracking(0f),
        ),
        headlineSmall = base.copy(
            fontFamily = display, fontWeight = FontWeight.Bold,
            fontSize = 24.sp, lineHeight = 32.sp, letterSpacing = tracking(0f),
        ),
        titleLarge = base.copy(
            fontFamily = display, fontWeight = FontWeight.Bold,
            fontSize = 22.sp, lineHeight = 28.sp, letterSpacing = tracking(-0.2f),
        ),
        titleMedium = base.copy(
            fontFamily = display, fontWeight = FontWeight.Medium,
            fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = tracking(0f),
        ),
        titleSmall = base.copy(
            fontFamily = display, fontWeight = FontWeight.Medium,
            fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = tracking(0.1f),
        ),
        bodyLarge = base.copy(
            fontFamily = body, fontWeight = FontWeight.Normal,
            fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = tracking(0f),
        ),
        bodyMedium = base.copy(
            fontFamily = body, fontWeight = FontWeight.Normal,
            fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = tracking(0f),
        ),
        bodySmall = base.copy(
            fontFamily = body, fontWeight = FontWeight.Normal,
            fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = tracking(0.1f),
        ),
        labelLarge = base.copy(
            fontFamily = body, fontWeight = FontWeight.Medium,
            fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = tracking(0.1f),
        ),
        labelMedium = base.copy(
            fontFamily = body, fontWeight = FontWeight.Medium,
            fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = tracking(0.2f),
        ),
        labelSmall = base.copy(
            fontFamily = body, fontWeight = FontWeight.Medium,
            fontSize = 11.sp, lineHeight = 16.sp, letterSpacing = tracking(0.2f),
        ),
    )
}

/** Default (English) typography, kept for backward-compatible references. */
val Typography: Typography = devzTypography(arabic = false)

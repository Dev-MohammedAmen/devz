package com.mohamed.devz.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp
import com.mohamed.devz.ui.theme.extendedColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * The devZ backdrop: page colour, two soft glows (brand cyan and azure) and a dot grid
 * that is only visible inside the first glow. Adapts to light and dark.
 *
 * Centres are fractions of the size (0..1 on each axis) and are read while drawing, so
 * moving them only redraws.
 */
@Composable
fun Modifier.brandCanvas(
    accentCenter: () -> Offset = { Offset(0.1f, 0f) },
    glowCenter: () -> Offset = { Offset(1f, 0.06f) },
): Modifier {
    val scheme = MaterialTheme.colorScheme
    val glow = MaterialTheme.extendedColors.glow
    val dark = scheme.background.luminance() < 0.5f
    val accentAlpha = if (dark) 0.17f else 0.13f
    val glowAlpha = if (dark) 0.15f else 0.11f
    val dotAlpha = if (dark) 0.16f else 0.13f

    return drawWithCache {
        val step = 24.dp.toPx()
        val (width, height) = size
        val dots = buildList {
            var y = step / 2
            while (y < height) {
                var x = step / 2
                while (x < width) {
                    add(Offset(x, y))
                    x += step
                }
                y += step
            }
        }
        val dotSize = 1.6.dp.toPx()
        val reach = size.maxDimension * 0.42f

        onDrawBehind {
            val accent = accentCenter().scaledTo(size.width, size.height)
            drawRect(scheme.background)
            drawRect(softGlow(scheme.primary, accentAlpha, accent, reach))
            drawRect(softGlow(glow, glowAlpha, glowCenter().scaledTo(size.width, size.height), reach))
            drawPoints(
                points = dots,
                pointMode = PointMode.Points,
                brush = Brush.radialGradient(
                    colors = listOf(scheme.primary.copy(alpha = dotAlpha), Color.Transparent),
                    center = accent,
                    radius = reach,
                ),
                strokeWidth = dotSize,
                cap = StrokeCap.Round,
            )
        }
    }
}

private fun Offset.scaledTo(width: Float, height: Float) = Offset(x * width, y * height)

private fun softGlow(color: Color, alpha: Float, center: Offset, radius: Float) = Brush.radialGradient(
    0f to color.copy(alpha = alpha),
    0.45f to color.copy(alpha = alpha * 0.38f),
    1f to Color.Transparent,
    center = center,
    radius = radius,
)

/**
 * Full-screen [brandCanvas] for the immersive entry screens (Splash, Onboarding, Auth,
 * Banned). Its glows drift slowly around [accentCenter].
 *
 * The backdrop always fills the window; [modifier] (usually the system-bar padding)
 * applies to the [content] only.
 */
@Composable
fun BrandBackground(
    modifier: Modifier = Modifier,
    accentCenter: Offset = Offset(0.5f, 0.45f),
    content: @Composable BoxScope.() -> Unit,
) {
    val transition = rememberInfiniteTransition(label = "backdrop")
    val turn = transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(durationMillis = 14_000, easing = LinearEasing)),
        label = "backdropDrift",
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .brandCanvas(
                accentCenter = {
                    accentCenter + Offset(cos(turn.value) * 0.10f, sin(turn.value) * 0.05f)
                },
                glowCenter = {
                    Offset(0.85f - cos(turn.value) * 0.12f, 0.92f + sin(turn.value) * 0.05f)
                },
            )
    ) {
        Box(modifier = modifier.fillMaxSize(), content = content)
    }
}

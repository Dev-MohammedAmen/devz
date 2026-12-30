package com.mohamed.devz.ui.components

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
import androidx.compose.ui.unit.dp

/**
 * The devZ backdrop: the page colour with a faint dot grid, like drafting paper, that
 * fades out around [center] (a fraction of the size, 0..1 on each axis).
 */
@Composable
fun Modifier.brandCanvas(center: Offset = Offset(0.5f, 0f)): Modifier {
    val background = MaterialTheme.colorScheme.background
    val ink = MaterialTheme.colorScheme.onBackground
    val tint = MaterialTheme.colorScheme.primary

    return drawWithCache {
        val step = 22.dp.toPx()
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
        val focus = Offset(width * center.x, height * center.y)
        val reach = size.maxDimension * 0.5f
        val dotBrush = Brush.radialGradient(
            colors = listOf(ink.copy(alpha = 0.13f), Color.Transparent),
            center = focus,
            radius = reach,
        )
        val washBrush = Brush.radialGradient(
            colors = listOf(tint.copy(alpha = 0.05f), Color.Transparent),
            center = focus,
            radius = reach,
        )
        val dotSize = 1.3.dp.toPx()

        onDrawBehind {
            drawRect(background)
            drawRect(washBrush)
            drawPoints(
                points = dots,
                pointMode = PointMode.Points,
                brush = dotBrush,
                strokeWidth = dotSize,
                cap = StrokeCap.Round,
            )
        }
    }
}

/**
 * Full-screen [brandCanvas] for the immersive entry screens (Splash, Onboarding, Auth,
 * Banned).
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
    Box(
        modifier = Modifier
            .fillMaxSize()
            .brandCanvas(accentCenter)
    ) {
        Box(modifier = modifier.fillMaxSize(), content = content)
    }
}

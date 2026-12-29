package com.mohamed.devz.ui.motion

import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Circular gradient outline, used around a profile picture. It turns slowly while
 * [spinning]; otherwise no animation runs at all.
 */
@Composable
fun Modifier.orbitRing(colors: List<Color>, spinning: Boolean): Modifier {
    val angle: () -> Float = if (spinning) {
        val turn = rememberInfiniteTransition(label = "orbitRing").animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(tween(durationMillis = 6_000, easing = LinearEasing)),
            label = "orbitAngle",
        );
        { turn.value }
    } else {
        { 0f }
    }
    // A sweep must end on its first colour, or a seam shows where it wraps around.
    val loop = if (colors.first() == colors.last()) colors else colors + colors.first()

    return drawBehind {
        val width = 2.5.dp.toPx()
        rotate(angle()) {
            drawCircle(
                brush = Brush.sweepGradient(loop),
                radius = (size.minDimension - width) / 2,
                style = Stroke(width),
            )
        }
    }
}

/** Gentle endless hover for a hero illustration. */
@Composable
fun Modifier.floating(): Modifier {
    val lift = rememberInfiniteTransition(label = "floating").animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2_600, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "floatingLift",
    )
    return graphicsLayer { translationY = lift.value * 7.dp.toPx() }
}

private const val HALO_LAYERS = 9

/**
 * Soft coloured glow under a raised element. Drawn by hand because a tinted platform
 * shadow shows a hard cut-out edge below wide shapes.
 */
fun Modifier.halo(
    color: Color,
    cornerRadius: Dp,
    spread: Dp = 14.dp,
    intensity: Float = 0.16f,
): Modifier = drawBehind {
    val drop = spread.toPx() * 0.35f
    for (layer in 1..HALO_LAYERS) {
        val grow = spread.toPx() * layer / HALO_LAYERS
        drawRoundRect(
            color = color,
            topLeft = Offset(-grow, -grow + drop),
            size = Size(size.width + 2 * grow, size.height + 2 * grow),
            cornerRadius = CornerRadius(cornerRadius.toPx() + grow),
            alpha = intensity / HALO_LAYERS,
        )
    }
}

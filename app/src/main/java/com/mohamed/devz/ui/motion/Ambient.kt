package com.mohamed.devz.ui.motion

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private const val SHADOW_LAYERS = 9

/**
 * Soft neutral shadow under a floating element. Drawn by hand because the platform one
 * shows a hard cut-out edge below wide, low shapes.
 */
@Composable
fun Modifier.softShadow(cornerRadius: Dp, spread: Dp = 18.dp): Modifier {
    // The same darkness reads far stronger on paper than on ink.
    val strength = if (MaterialTheme.colorScheme.background.luminance() > 0.5f) 0.09f else 0.36f
    return drawBehind { drawSoftShadow(cornerRadius, spread, strength) }
}

private fun DrawScope.drawSoftShadow(cornerRadius: Dp, spread: Dp, strength: Float) {
    val drop = spread.toPx() * 0.5f
    for (layer in 1..SHADOW_LAYERS) {
        val grow = spread.toPx() * layer / SHADOW_LAYERS
        drawRoundRect(
            color = Color.Black,
            topLeft = Offset(-grow, -grow + drop),
            size = Size(size.width + 2 * grow, size.height + 2 * grow),
            cornerRadius = CornerRadius(cornerRadius.toPx() + grow),
            alpha = strength / SHADOW_LAYERS,
        )
    }
}

package com.mohamed.devz.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import com.mohamed.devz.ui.theme.extendedColors

/**
 * The app-standard card: one container tone, one radius and a hairline border that is
 * slightly brighter at the top, as if lit from above. [accentBorder] swaps it for the
 * signature gradient to single a card out.
 * When [onClick] is provided it also ripples inside its shape and presses in slightly.
 */
@Composable
fun DevzSurfaceCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    shape: Shape = MaterialTheme.shapes.large,
    color: Color = MaterialTheme.colorScheme.surfaceContainer,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant,
    accentBorder: Boolean = false,
    content: @Composable () -> Unit,
) {
    val borderBrush = if (accentBorder) {
        MaterialTheme.extendedColors.brandBrush
    } else {
        Brush.verticalGradient(listOf(lerp(borderColor, Color.White, 0.16f), borderColor))
    }
    val border = BorderStroke(1.dp, borderBrush)
    if (onClick == null) {
        Surface(
            modifier = modifier,
            shape = shape,
            color = color,
            border = border,
            content = content,
        )
    } else {
        val interactionSource = remember { MutableInteractionSource() }
        Surface(
            onClick = onClick,
            modifier = modifier.pressScale(interactionSource, pressedScale = 0.98f),
            shape = shape,
            color = color,
            border = border,
            interactionSource = interactionSource,
            content = content,
        )
    }
}

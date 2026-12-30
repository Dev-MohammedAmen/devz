package com.mohamed.devz.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

private val CardShape = RoundedCornerShape(20.dp)

/**
 * The app-standard card: one container tone, one radius and a hairline border.
 * When [onClick] is provided it also ripples inside its shape and presses in slightly.
 */
@Composable
fun DevzSurfaceCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    shape: Shape = CardShape,
    color: Color = MaterialTheme.colorScheme.surfaceContainer,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant,
    content: @Composable () -> Unit,
) {
    val border = BorderStroke(1.dp, borderColor)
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
            modifier = modifier.pressScale(interactionSource, pressedScale = 0.985f),
            shape = shape,
            color = color,
            border = border,
            interactionSource = interactionSource,
            content = content,
        )
    }
}

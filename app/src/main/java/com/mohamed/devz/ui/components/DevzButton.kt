package com.mohamed.devz.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.extendedColors
import com.mohamed.devz.ui.theme.spacing

private val DevzButtonShape: Shape = RoundedCornerShape(16.dp)

/**
 * Primary CTA, the only filled button on a screen. Full width by default; pass
 * [fillWidth] = false for compact actions such as a toolbar button.
 */
@Composable
fun DevzButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    fillWidth: Boolean = true,
    height: Dp = 52.dp,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val extended = MaterialTheme.extendedColors
    val isFilled = enabled || loading

    Button(
        onClick = onClick,
        modifier = modifier
            .then(if (fillWidth) Modifier.fillMaxWidth() else Modifier)
            .height(height)
            .pressScale(interactionSource)
            .then(
                if (isFilled) {
                    Modifier
                        .clip(DevzButtonShape)
                        .background(extended.brandBrush)
                } else {
                    Modifier
                }
            ),
        enabled = enabled && !loading,
        shape = DevzButtonShape,
        interactionSource = interactionSource,
        contentPadding = PaddingValues(horizontal = 20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = extended.onBrand,
            disabledContainerColor = if (loading) {
                Color.Transparent
            } else {
                MaterialTheme.colorScheme.surfaceContainerHighest
            },
            disabledContentColor = if (loading) extended.onBrand else MaterialTheme.colorScheme.outline,
        ),
    ) {
        Crossfade(
            targetState = loading,
            animationSpec = tween(DevzMotion.MEDIUM),
            label = "buttonLoading",
        ) { isLoading ->
            Box(contentAlignment = Alignment.Center) {
                // The label keeps its space while loading, so the button never resizes.
                Row(
                    modifier = Modifier.alpha(if (isLoading) 0f else 1f),
                    horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.sm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    leadingIcon?.invoke()
                    Text(
                        text = label,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontWeight = FontWeight.Bold,
                        fontSize = if (height < 48.dp) 14.sp else 16.sp,
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
                if (isLoading) {
                    CircularProgressIndicator(
                        color = extended.onBrand,
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                    )
                }
            }
        }
    }
}

/** Outlined (secondary) CTA. Same geometry as [DevzButton]. */
@Composable
fun DevzOutlinedButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val interactionSource = remember { MutableInteractionSource() }
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
            .pressScale(interactionSource),
        enabled = enabled,
        shape = DevzButtonShape,
        interactionSource = interactionSource,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = MaterialTheme.colorScheme.primary,
        ),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            leadingIcon?.invoke()
            Text(
                text = label,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}

/** Text-only action (link-style button). */
@Composable
fun DevzTextButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    TextButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
    ) {
        Text(
            text = label,
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}
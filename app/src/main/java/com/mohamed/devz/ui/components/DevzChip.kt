package com.mohamed.devz.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.spacing

/**
 * A chip that can be rendered as static, selectable, or removable
 * (dismiss shown when [onRemove] is provided).
 */
@Composable
fun DevzChip(
    label: String,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    onClick: (() -> Unit)? = null,
    onRemove: (() -> Unit)? = null,
    leadingIcon: ImageVector? = null,
    accent: Color = MaterialTheme.colorScheme.primary,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(50)
    val background by animateColorAsState(
        targetValue = if (selected) {
            accent.copy(alpha = 0.14f)
        } else {
            MaterialTheme.colorScheme.surfaceContainer
        },
        animationSpec = tween(DevzMotion.MEDIUM),
        label = "chipBackground",
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) {
            accent
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        animationSpec = tween(DevzMotion.MEDIUM),
        label = "chipContent",
    )

    Box(
        modifier = modifier
            .clip(shape)
            .background(background)
            .border(
                BorderStroke(
                    width = 1.dp,
                    color = if (selected) accent.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant,
                ),
                shape,
            )
            .then(
                if (onClick != null) {
                    Modifier
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            onClick = onClick,
                        )
                        .pressScale(interactionSource)
                } else {
                    Modifier
                }
            )
            .padding(horizontal = 14.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            leadingIcon?.let {
                Icon(
                    imageVector = it,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(14.dp),
                )
            }
            Text(
                text = label,
                color = contentColor,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                fontSize = 13.sp,
                style = MaterialTheme.typography.labelLarge,
            )
            if (onRemove != null) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Remove $label",
                    tint = contentColor,
                    modifier = Modifier
                        .size(16.dp)
                        .clickable(onClick = onRemove),
                )
            }
        }
    }
}
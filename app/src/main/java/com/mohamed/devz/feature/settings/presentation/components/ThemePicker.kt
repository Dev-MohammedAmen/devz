package com.mohamed.devz.feature.settings.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mohamed.devz.R
import com.mohamed.devz.ui.components.pressScale
import com.mohamed.devz.ui.theme.DevzDarkColorScheme
import com.mohamed.devz.ui.theme.DevzLightColorScheme
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.ThemeMode

private val PreviewShape = RoundedCornerShape(14.dp)

/** Theme options shown as tiny screens instead of words alone. */
@Composable
fun ThemePicker(
    selected: ThemeMode,
    onSelect: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        listOf(ThemeMode.SYSTEM, ThemeMode.LIGHT, ThemeMode.DARK).forEach { mode ->
            ThemeOption(
                mode = mode,
                isSelected = mode == selected,
                onClick = { onSelect(mode) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun ThemeOption(
    mode: ThemeMode,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val outline by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.outlineVariant
        },
        animationSpec = tween(DevzMotion.MEDIUM),
        label = "themeOutline",
    )
    Column(
        modifier = modifier
            .selectable(
                selected = isSelected,
                onClick = onClick,
                role = Role.RadioButton,
                interactionSource = interactionSource,
                indication = null,
            )
            .pressScale(interactionSource),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(92.dp)
                .border(if (isSelected) 2.dp else 1.dp, outline, PreviewShape)
                .padding(4.dp)
                .clip(RoundedCornerShape(10.dp))
                .drawBehind {
                    when (mode) {
                        ThemeMode.LIGHT -> drawMiniScreen(DevzLightColorScheme)
                        ThemeMode.DARK -> drawMiniScreen(DevzDarkColorScheme)
                        ThemeMode.SYSTEM -> {
                            drawMiniScreen(DevzLightColorScheme)
                            val lowerHalf = Path().apply {
                                moveTo(size.width, 0f)
                                lineTo(size.width, size.height)
                                lineTo(0f, size.height)
                                close()
                            }
                            clipPath(lowerHalf) { drawMiniScreen(DevzDarkColorScheme) }
                        }
                    }
                },
        )
        Text(
            text = stringResource(
                when (mode) {
                    ThemeMode.SYSTEM -> R.string.theme_system
                    ThemeMode.LIGHT -> R.string.theme_light
                    ThemeMode.DARK -> R.string.theme_dark
                }
            ),
            color = if (isSelected) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
}

/** A feed in miniature: heading, one question card and the primary action. */
private fun DrawScope.drawMiniScreen(colors: ColorScheme) {
    fun block(x: Float, y: Float, width: Float, height: Float, radius: Float, color: Color) =
        drawRoundRect(
            color = color,
            topLeft = Offset(size.width * x, y.dp.toPx()),
            size = Size(size.width * width, height.dp.toPx()),
            cornerRadius = CornerRadius(radius.dp.toPx()),
        )

    drawRect(colors.background)
    block(x = 0.1f, y = 9f, width = 0.34f, height = 5f, radius = 2.5f, color = colors.onSurface)
    block(x = 0.1f, y = 21f, width = 0.8f, height = 38f, radius = 5f, color = colors.surfaceContainer)
    block(x = 0.18f, y = 29f, width = 0.58f, height = 4f, radius = 2f, color = colors.onSurface)
    block(x = 0.18f, y = 38f, width = 0.46f, height = 3f, radius = 1.5f, color = colors.onSurfaceVariant)
    block(x = 0.18f, y = 47f, width = 0.16f, height = 4f, radius = 2f, color = colors.tertiary)
    block(x = 0.1f, y = 66f, width = 0.8f, height = 10f, radius = 5f, color = colors.primary)
}

@Preview
@Composable
private fun PreviewThemePicker() {
    DevzTheme { ThemePicker(selected = ThemeMode.DARK, onSelect = {}) }
}

package com.mohamed.devz.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.layout.boundsInParent
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.DevzTheme

/**
 * Text tabs on a hairline with one underline that glides and stretches between them.
 *
 * [position] is the underline location in tab units (1.5 = halfway between the second
 * and third tab) and is read while drawing. By default it springs to [selectedIndex];
 * pass [PagerState.tabPosition] to make it follow the finger.
 */
@Composable
fun DevzTabs(
    titles: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    position: (() -> Float)? = null,
) {
    val springPosition = animateFloatAsState(
        targetValue = selectedIndex.toFloat(),
        animationSpec = spring(dampingRatio = 0.82f, stiffness = 420f),
        label = "tabPosition",
    )
    val underlinePosition = position ?: { springPosition.value }
    val bounds = remember(titles.size) {
        mutableStateListOf<Rect>().apply { repeat(titles.size) { add(Rect.Zero) } }
    }
    val hairline = MaterialTheme.colorScheme.outlineVariant
    val underline = MaterialTheme.colorScheme.onSurface

    Row(
        modifier = modifier
            .fillMaxWidth()
            .drawBehind {
                val thin = 1.dp.toPx()
                val thick = 2.dp.toPx()
                drawRect(hairline, topLeft = Offset(0f, size.height - thin), size = Size(size.width, thin))

                val at = underlinePosition().coerceIn(0f, titles.lastIndex.toFloat())
                val from = bounds[at.toInt()]
                val to = bounds[(at.toInt() + 1).coerceAtMost(titles.lastIndex)]
                val part = at - at.toInt()
                val left = lerp(from.left, to.left, part)
                val right = lerp(from.right, to.right, part)
                drawRoundRect(
                    color = underline,
                    topLeft = Offset(left, size.height - thick),
                    size = Size(right - left, thick),
                    cornerRadius = CornerRadius(thick / 2),
                )
            }
            .selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        titles.forEachIndexed { index, title ->
            val isSelected = index == selectedIndex
            val color by animateColorAsState(
                targetValue = if (isSelected) {
                    MaterialTheme.colorScheme.onSurface
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                animationSpec = tween(DevzMotion.MEDIUM),
                label = "tabColor",
            )
            Box(
                modifier = Modifier
                    .onPlaced { bounds[index] = it.boundsInParent() }
                    .height(48.dp)
                    .selectable(
                        selected = isSelected,
                        onClick = { onSelect(index) },
                        role = Role.Tab,
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = title,
                    color = color,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}

/** Live page position, including the drag in progress. */
fun PagerState.tabPosition(): Float = currentPage + currentPageOffsetFraction

@Preview
@Composable
private fun PreviewDevzTabs() {
    DevzTheme {
        DevzTabs(titles = listOf("For You", "Following"), selectedIndex = 0, onSelect = {})
    }
}

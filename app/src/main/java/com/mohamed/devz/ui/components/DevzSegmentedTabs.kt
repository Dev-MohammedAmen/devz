package com.mohamed.devz.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.DevzTheme

private val TrackShape = RoundedCornerShape(16.dp)

/**
 * Tabs on a shared track with one thumb that glides between them.
 *
 * [position] is the thumb location in tab units (1.5 = halfway between the second and
 * third tab) and is read while drawing. By default it springs to [selectedIndex];
 * pass [PagerState.tabPosition] to make it follow the finger.
 */
@Composable
fun DevzSegmentedTabs(
    titles: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    position: (() -> Float)? = null,
) {
    val springPosition = animateFloatAsState(
        targetValue = selectedIndex.toFloat(),
        animationSpec = spring(dampingRatio = 0.78f, stiffness = 420f),
        label = "segmentPosition",
    )
    val thumbPosition = position ?: { springPosition.value }
    val thumbColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(46.dp)
            .clip(TrackShape)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, TrackShape)
            .drawBehind {
                val inset = 4.dp.toPx()
                val slot = size.width / titles.size
                val fromStart = thumbPosition() * slot
                val left = if (layoutDirection == LayoutDirection.Rtl) size.width - fromStart - slot else fromStart
                drawRoundRect(
                    color = thumbColor,
                    topLeft = Offset(left + inset, inset),
                    size = Size(slot - 2 * inset, size.height - 2 * inset),
                    cornerRadius = CornerRadius(12.dp.toPx()),
                )
            }
            .selectableGroup(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        titles.forEachIndexed { index, title ->
            val isSelected = index == selectedIndex
            val color by animateColorAsState(
                targetValue = if (isSelected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                animationSpec = tween(DevzMotion.MEDIUM),
                label = "segmentColor",
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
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
                    fontSize = if (titles.size > 2) 12.sp else 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(horizontal = 6.dp),
                )
            }
        }
    }
}

/** Live page position, including the drag in progress. */
fun PagerState.tabPosition(): Float = currentPage + currentPageOffsetFraction

@Preview
@Composable
private fun PreviewDevzSegmentedTabs() {
    DevzTheme {
        DevzSegmentedTabs(titles = listOf("For You", "Following"), selectedIndex = 0, onSelect = {})
    }
}

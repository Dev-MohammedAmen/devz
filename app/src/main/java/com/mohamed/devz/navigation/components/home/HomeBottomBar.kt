package com.mohamed.devz.navigation.components.home

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.R
import com.mohamed.devz.ui.components.pressScale
import com.mohamed.devz.ui.motion.halo
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.extendedColors

/** Tab indices owned by [HomeViewModel]; index 1 is the "ask" action, not a tab. */
internal const val TAB_FEED = 0
internal const val TAB_NOTIFICATIONS = 2
internal const val TAB_JOBS = 3
internal const val TAB_PROFILE = 4

private val BarHeight = 66.dp
private val BarShape = RoundedCornerShape(26.dp)
private const val SLOTS = 5
private const val ADD_SLOT = 1

/** Visual order of the bar. The add action sits in the middle, whatever its index is. */
private val SlotOrder = listOf(TAB_FEED, TAB_NOTIFICATIONS, ADD_SLOT, TAB_JOBS, TAB_PROFILE)

/**
 * Floating bottom navigation: four labelled tabs around the primary "ask a question"
 * action, with one highlight that glides to the selected tab. Content scrolls behind it
 * and fades out towards the edge; lists end with `spacing.bottomBar`.
 */
@Composable
internal fun HomeBottomBar(
    selectedIndex: Int,
    unreadCount: Int,
    onTabSelected: (Int) -> Unit,
    onAddQuestion: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val background = MaterialTheme.colorScheme.background
    val highlight = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
    val slot = animateFloatAsState(
        targetValue = SlotOrder.indexOf(selectedIndex).coerceAtLeast(0).toFloat(),
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 380f),
        label = "navHighlight",
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Brush.verticalGradient(0f to Color.Transparent, 0.55f to background))
            .padding(start = 14.dp, end = 14.dp, top = 20.dp, bottom = 10.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(BarHeight)
                .halo(color = MaterialTheme.extendedColors.glow, cornerRadius = 26.dp, spread = 18.dp, intensity = 0.09f)
                .clip(BarShape)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                .border(
                    width = 1.dp,
                    brush = Brush.verticalGradient(
                        listOf(
                            lerp(MaterialTheme.colorScheme.outlineVariant, Color.White, 0.22f),
                            MaterialTheme.colorScheme.outlineVariant,
                        )
                    ),
                    shape = BarShape,
                )
                .drawBehind {
                    val slotWidth = size.width / SLOTS
                    val centerFromStart = (slot.value + 0.5f) * slotWidth
                    val pill = Size(58.dp.toPx().coerceAtMost(slotWidth), 32.dp.toPx())
                    val x = if (layoutDirection == LayoutDirection.Rtl) size.width - centerFromStart else centerFromStart
                    drawRoundRect(
                        color = highlight,
                        topLeft = Offset(x - pill.width / 2, 8.dp.toPx()),
                        size = pill,
                        cornerRadius = CornerRadius(pill.height / 2),
                    )
                }
                .selectableGroup(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val slotModifier = Modifier.weight(1f)
            NavTab(
                label = stringResource(R.string.nav_home),
                icon = Icons.Outlined.Home,
                selectedIcon = Icons.Rounded.Home,
                isSelected = selectedIndex == TAB_FEED,
                onClick = { onTabSelected(TAB_FEED) },
                modifier = slotModifier,
            )
            NavTab(
                label = stringResource(R.string.nav_notifications),
                icon = Icons.Outlined.Notifications,
                selectedIcon = Icons.Rounded.Notifications,
                isSelected = selectedIndex == TAB_NOTIFICATIONS,
                onClick = { onTabSelected(TAB_NOTIFICATIONS) },
                badgeCount = unreadCount,
                modifier = slotModifier,
            )
            Box(modifier = slotModifier, contentAlignment = Alignment.Center) {
                AddQuestionButton(onClick = onAddQuestion)
            }
            NavTab(
                label = stringResource(R.string.nav_jobs),
                icon = Icons.Outlined.WorkOutline,
                selectedIcon = Icons.Rounded.Work,
                isSelected = selectedIndex == TAB_JOBS,
                onClick = { onTabSelected(TAB_JOBS) },
                modifier = slotModifier,
            )
            NavTab(
                label = stringResource(R.string.nav_profile),
                icon = Icons.Outlined.Person,
                selectedIcon = Icons.Rounded.Person,
                isSelected = selectedIndex == TAB_PROFILE,
                onClick = { onTabSelected(TAB_PROFILE) },
                modifier = slotModifier,
            )
        }
    }
}

@Composable
private fun NavTab(
    label: String,
    icon: ImageVector,
    selectedIcon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    badgeCount: Int = 0,
) {
    val contentColor by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        animationSpec = tween(DevzMotion.MEDIUM),
        label = "navTabColor",
    )
    val iconScale = animateFloatAsState(
        targetValue = if (isSelected) 1.1f else 1f,
        animationSpec = spring(dampingRatio = 0.42f, stiffness = 420f),
        label = "navTabScale",
    )

    Column(
        modifier = modifier
            .fillMaxHeight()
            .selectable(
                selected = isSelected,
                onClick = onClick,
                role = Role.Tab,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            )
            .padding(top = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier.height(32.dp),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = if (isSelected) selectedIcon else icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier
                    .size(24.dp)
                    .graphicsLayer {
                        scaleX = iconScale.value
                        scaleY = iconScale.value
                    },
            )
            androidx.compose.animation.AnimatedVisibility(
                visible = badgeCount > 0,
                enter = scaleIn(spring(dampingRatio = 0.5f, stiffness = 500f)),
                exit = scaleOut(tween(DevzMotion.FAST)),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = 12.dp),
            ) {
                UnreadBadge(count = badgeCount)
            }
        }
        Text(
            text = label,
            color = contentColor,
            fontSize = 10.sp,
            lineHeight = 15.sp,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.labelSmall,
        )
    }
}

@Composable
private fun UnreadBadge(count: Int) {
    Box(
        modifier = Modifier
            .defaultMinSize(minWidth = 16.dp, minHeight = 16.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.error)
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = if (count > 9) "9+" else count.toString(),
            color = MaterialTheme.colorScheme.onError,
            fontSize = 10.sp,
            lineHeight = 14.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelSmall,
        )
    }
}

@Composable
private fun AddQuestionButton(onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val turn = animateFloatAsState(
        targetValue = if (isPressed) 90f else 0f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 380f),
        label = "addTurn",
    )
    val shape = RoundedCornerShape(18.dp)
    val extended = MaterialTheme.extendedColors

    Box(
        modifier = Modifier
            .pressScale(interactionSource, pressedScale = 0.9f)
            .size(50.dp)
            .halo(color = extended.glow, cornerRadius = 18.dp, spread = 7.dp, intensity = 0.2f)
            .clip(shape)
            .background(extended.brandBrush)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Rounded.Add,
            contentDescription = stringResource(R.string.nav_add),
            tint = extended.onBrand,
            modifier = Modifier
                .size(28.dp)
                .graphicsLayer { rotationZ = turn.value },
        )
    }
}

@Preview
@Composable
private fun PreviewHomeBottomBar() {
    DevzTheme {
        HomeBottomBar(
            selectedIndex = TAB_FEED,
            unreadCount = 3,
            onTabSelected = {},
            onAddQuestion = {},
        )
    }
}

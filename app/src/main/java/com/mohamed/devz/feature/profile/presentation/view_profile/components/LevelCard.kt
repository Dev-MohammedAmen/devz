package com.mohamed.devz.feature.profile.presentation.view_profile.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.progressSemantics
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.R
import com.mohamed.devz.feature.profile.presentation.view_profile.util.TierCount
import com.mohamed.devz.feature.profile.presentation.view_profile.util.TierLevel
import com.mohamed.devz.ui.components.DevzAvatar
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.spacing

/** The avatar inside a ring that fills up on the way to the next level. */
@Composable
fun LevelAvatar(
    imageUrl: String,
    name: String,
    level: TierLevel,
    modifier: Modifier = Modifier,
) {
    val progress = animatedProgress(level)
    val track = MaterialTheme.colorScheme.surfaceContainerHighest
    val accent = MaterialTheme.colorScheme.tertiary

    Box(
        modifier = modifier
            .size(88.dp)
            .drawBehind {
                val stroke = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                val inset = stroke.width / 2
                val arcSize = Size(size.width - stroke.width, size.height - stroke.width)
                val sweep = 360f * progress.value
                drawArc(track, 0f, 360f, useCenter = false, Offset(inset, inset), arcSize, style = stroke)
                if (sweep > 0f) {
                    drawArc(
                        color = accent,
                        startAngle = -90f,
                        sweepAngle = if (layoutDirection == LayoutDirection.Rtl) -sweep else sweep,
                        useCenter = false,
                        topLeft = Offset(inset, inset),
                        size = arcSize,
                        style = stroke,
                    )
                }
            },
        contentAlignment = Alignment.Center,
    ) {
        DevzAvatar(imageUrl = imageUrl, name = name, size = 74.dp)
    }
}

/** Current level, points and a track with one segment per tier. */
@Composable
fun LevelCard(level: TierLevel, modifier: Modifier = Modifier) {
    DevzSurfaceCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(MaterialTheme.spacing.lg)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = stringResource(R.string.gamif_level, level.index + 1),
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 16.sp,
                    style = MaterialTheme.typography.titleLarge,
                )
                Text(
                    text = stringResource(level.nameRes),
                    color = MaterialTheme.colorScheme.tertiary,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = stringResource(R.string.gamif_points, level.points.coerceAtLeast(0)),
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            TierTrack(
                level = level,
                modifier = Modifier.padding(top = 14.dp, bottom = 10.dp),
            )
            Text(
                text = level.nextNameRes?.let { next ->
                    stringResource(R.string.gamif_next_tier, level.pointsToNext, stringResource(next))
                } ?: stringResource(R.string.gamif_max_level),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

/** One segment per tier: passed tiers are full, the current one fills with progress. */
@Composable
fun TierTrack(level: TierLevel, modifier: Modifier = Modifier) {
    val progress = animatedProgress(level)
    val track = MaterialTheme.colorScheme.surfaceContainerHighest
    val accent = MaterialTheme.colorScheme.tertiary

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(6.dp)
            .progressSemantics(level.progress)
            .drawBehind {
                val gap = 5.dp.toPx()
                val width = (size.width - gap * (TierCount - 1)) / TierCount
                val radius = CornerRadius(size.height / 2)
                val isRtl = layoutDirection == LayoutDirection.Rtl
                repeat(TierCount) { index ->
                    val start = index * (width + gap)
                    fun segment(length: Float, color: Color) = drawRoundRect(
                        color = color,
                        topLeft = Offset(if (isRtl) size.width - start - length else start, 0f),
                        size = Size(length, size.height),
                        cornerRadius = radius,
                    )
                    segment(width, track)
                    val filled = when {
                        index < level.index -> 1f
                        index == level.index -> progress.value
                        else -> 0f
                    }
                    if (filled > 0f) segment((width * filled).coerceAtLeast(size.height), accent)
                }
            },
    )
}

/** Fills once from empty when it first appears, then follows [level]. */
@Composable
private fun animatedProgress(level: TierLevel): State<Float> {
    var isShown by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { isShown = true }
    return animateFloatAsState(
        targetValue = if (isShown) level.progress else 0f,
        animationSpec = tween(durationMillis = 900, easing = DevzMotion.Standard),
        label = "levelProgress",
    )
}

@Preview
@Composable
private fun PreviewLevelCard() {
    DevzTheme { LevelCard(level = TierLevel(points = 420)) }
}

package com.mohamed.devz.feature.onboarding.presentation.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.R
import com.mohamed.devz.feature.profile.presentation.view_profile.components.LevelCard
import com.mohamed.devz.feature.profile.presentation.view_profile.util.TierLevel
import com.mohamed.devz.feature.question.presentation.components.CodeLines
import com.mohamed.devz.feature.question.presentation.components.LanguageLabel
import com.mohamed.devz.feature.question.presentation.question_details.components.TagChip
import com.mohamed.devz.feature.question.presentation.util.SyntaxLanguage
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.components.IconLabel
import com.mohamed.devz.ui.components.IconTile
import com.mohamed.devz.ui.components.WindowDots
import com.mohamed.devz.ui.components.phase
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.extendedColors

private const val SCENE_MILLIS = 1_500

private const val SNIPPET = """LazyColumn {
    items(
        items = questions,
        key = { it.id },
    ) { QuestionCard(it) }
}"""

/**
 * The onboarding pictures are the real interface with sample content, so what people see
 * first is what they get. Their pieces arrive one after another when the page opens.
 */
@Stable
private class SceneClock {
    val time = Animatable(0f)

    /** Rises and fades in during the [index]-th beat of the scene. */
    fun Modifier.beat(index: Int): Modifier = graphicsLayer {
        val progress = DevzMotion.Enter.transform(time.value.phase(0.12f + index * 0.2f, 0.5f + index * 0.2f))
        alpha = progress
        translationY = (1f - progress) * 28.dp.toPx()
    }
}

@Composable
private fun Scene(isActive: Boolean, content: @Composable SceneClock.() -> Unit) {
    val clock = remember { SceneClock() }
    LaunchedEffect(isActive) {
        if (isActive) clock.time.animateTo(1f, tween(SCENE_MILLIS, easing = LinearEasing))
    }
    Column(
        modifier = Modifier
            .widthIn(max = 360.dp)
            .fillMaxWidth()
            .clearAndSetSemantics {},
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) { clock.content() }
}

/** A question that already has its accepted answer. */
@Composable
fun QuestionScene(isActive: Boolean) {
    Scene(isActive) {
        DevzSurfaceCard(
            modifier = Modifier
                .fillMaxWidth()
                .beat(0),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                LanguageLabel(name = "Kotlin")
                Spacer(Modifier.height(10.dp))
                Text(
                    text = stringResource(R.string.onboarding_scene_question),
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 17.sp,
                    lineHeight = 24.sp,
                    style = MaterialTheme.typography.titleLarge,
                )
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    TagChip(text = "compose")
                    TagChip(text = "lazylist")
                }
            }
        }
        DevzSurfaceCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 28.dp)
                .beat(1),
            borderColor = MaterialTheme.extendedColors.success.copy(alpha = 0.45f),
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                IconLabel(
                    icon = Icons.Rounded.Check,
                    text = stringResource(R.string.profile_stat_accepted),
                    color = MaterialTheme.extendedColors.success,
                )
                Text(
                    text = stringResource(R.string.onboarding_scene_answer),
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 21.sp,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}

/** A snippet with a review comment under it. */
@Composable
fun ReviewScene(isActive: Boolean) {
    Scene(isActive) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .beat(0),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.extendedColors.codeBackground,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        ) {
            Column {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 11.dp)) { WindowDots() }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                CodeLines(
                    code = SNIPPET,
                    language = SyntaxLanguage.KOTLIN,
                    scrollable = false,
                    modifier = Modifier.padding(14.dp),
                )
            }
        }
        DevzSurfaceCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 28.dp)
                .beat(1),
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconTile(icon = Icons.Outlined.RateReview, size = 36.dp)
                Text(
                    text = stringResource(R.string.onboarding_scene_review),
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 21.sp,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}

/** Points coming in and the level they lead to. */
@Composable
fun ReputationScene(isActive: Boolean) {
    Scene(isActive) {
        PointsRow(
            label = stringResource(R.string.onboarding_scene_accepted),
            points = 3,
            accent = MaterialTheme.extendedColors.success,
            modifier = Modifier.beat(0),
        )
        PointsRow(
            label = stringResource(R.string.onboarding_scene_upvote),
            points = 1,
            accent = MaterialTheme.colorScheme.primary,
            modifier = Modifier.beat(1),
        )
        LevelCard(level = TierLevel(points = 420), modifier = Modifier.beat(2))
    }
}

@Composable
private fun PointsRow(label: String, points: Int, accent: Color, modifier: Modifier = Modifier) {
    DevzSurfaceCard(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconTile(
                icon = if (points > 1) Icons.Rounded.Check else Icons.Rounded.ArrowUpward,
                tint = accent,
                size = 36.dp,
            )
            Text(
                text = label,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = "+" + stringResource(R.string.gamif_points, points),
                color = accent,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

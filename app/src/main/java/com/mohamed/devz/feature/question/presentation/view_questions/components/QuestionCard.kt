package com.mohamed.devz.feature.question.presentation.view_questions.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.R
import com.mohamed.devz.feature.core.presentation.components.ProBadge
import com.mohamed.devz.feature.question.presentation.components.CodeLines
import com.mohamed.devz.feature.question.presentation.components.LanguageLabel
import com.mohamed.devz.feature.question.presentation.question_details.components.TagChip
import com.mohamed.devz.feature.question.presentation.util.syntaxLanguageOf
import com.mohamed.devz.feature.question.presentation.view_questions.util.QuestionFeedUiModel
import com.mohamed.devz.feature.report.presentation.ReportMenu
import com.mohamed.devz.ui.components.DevzAvatar
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.components.IconLabel
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.ThemeMode
import com.mohamed.devz.ui.theme.extendedColors
import com.mohamed.devz.ui.theme.spacing

/**
 * A question in the feed. Reads top to bottom like an issue: what language, the
 * question, the code, then who asked and whether anyone has answered.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuestionCard(
    question: QuestionFeedUiModel,
    onClick: () -> Unit,
    onAuthorClick: () -> Unit = {},
    onReport: (() -> Unit)? = null,
) {
    DevzSurfaceCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
    ) {
        Column(modifier = Modifier.padding(MaterialTheme.spacing.lg)) {
            MetaRow(question = question, onReport = onReport)

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = question.title,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 17.sp,
                lineHeight = 24.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleLarge
            )

            if (question.preview.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = question.preview,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 21.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            if (question.codeSnippet != null) {
                Spacer(modifier = Modifier.height(MaterialTheme.spacing.md))
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.extendedColors.codeBackground,
                    border = BorderStroke(1.dp, MaterialTheme.extendedColors.codeBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    CodeLines(
                        code = question.codeSnippet,
                        language = remember(question.category) { syntaxLanguageOf(question.category) },
                        maxLines = 4,
                        scrollable = false,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    )
                }
            }

            if (question.tags.isNotEmpty()) {
                Spacer(modifier = Modifier.height(MaterialTheme.spacing.md))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    question.tags.forEach { tag -> TagChip(text = tag.trim()) }
                }
            }

            Spacer(Modifier.height(14.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(Modifier.height(MaterialTheme.spacing.md))

            AuthorRow(question = question, onAuthorClick = onAuthorClick)
        }
    }
}

@Composable
private fun MetaRow(question: QuestionFeedUiModel, onReport: (() -> Unit)?) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 24.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        if (question.isPinned) {
            IconLabel(
                icon = Icons.Rounded.PushPin,
                text = stringResource(R.string.feed_pinned),
                color = MaterialTheme.colorScheme.tertiary,
            )
        }
        LanguageLabel(name = question.category)
        Text(
            text = "·",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall,
        )
        Box(modifier = Modifier.weight(1f)) {
            Text(
                text = if (question.isEdited) {
                    question.editedTimeAgo?.let { stringResource(R.string.feed_edited_with_time, it) }
                        ?: stringResource(R.string.feed_edited)
                } else {
                    question.timeAgo
                },
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodySmall,
            )
        }
        if (onReport != null) {
            // The button keeps its 48dp touch area without stretching the row.
            Box(modifier = Modifier.size(24.dp), contentAlignment = Alignment.Center) {
                ReportMenu(onReport = onReport)
            }
        }
    }
}

@Composable
private fun AuthorRow(question: QuestionFeedUiModel, onAuthorClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .clip(MaterialTheme.shapes.small)
                .clickable(onClick = onAuthorClick),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            DevzAvatar(
                imageUrl = question.authorAvatarUrl,
                name = question.authorName,
                size = 28.dp,
            )
            Text(
                text = question.authorName,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f, fill = false),
            )
            if (question.isAuthorPro) ProBadge()
        }

        IconLabel(icon = Icons.Outlined.ThumbUp, text = question.likes.toString())
        val isAnswered = question.answers > 0
        IconLabel(
            icon = if (isAnswered) Icons.Rounded.Check else Icons.Outlined.ChatBubbleOutline,
            text = pluralStringResource(R.plurals.feed_answers, question.answers, question.answers),
            color = if (isAnswered) {
                MaterialTheme.extendedColors.success
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
        )
    }
}

@Preview(name = "QuestionCard — Dark")
@Composable
private fun PreviewQuestionCardDark() {
    DevzTheme(themeMode = ThemeMode.DARK) { QuestionCardPreview() }
}

@Preview(name = "QuestionCard — Light")
@Composable
private fun PreviewQuestionCardLight() {
    DevzTheme(themeMode = ThemeMode.LIGHT) { QuestionCardPreview() }
}

@Composable
private fun QuestionCardPreview() {
    QuestionCard(
        question = QuestionFeedUiModel(
            id = 1,
            authorAccountId = 1,
            authorName = "Sarah Chen",
            authorAvatarUrl = "",
            timeAgo = "2h ago",
            category = "Kotlin",
            title = "How do I structure a coroutine pipeline?",
            preview = "I'm building a data pipeline with flows and want to know the cleanest way to handle backpressure.",
            codeSnippet = "flow { emit(1) }.buffer().collect {}",
            tags = listOf("kotlin", "coroutines"),
            likes = 42,
            answers = 7,
            isAuthorPro = true,
        ),
        onClick = {},
    )
}

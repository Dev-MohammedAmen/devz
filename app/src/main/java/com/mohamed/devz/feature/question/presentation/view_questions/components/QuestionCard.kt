package com.mohamed.devz.feature.question.presentation.view_questions.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.R
import com.mohamed.devz.feature.core.presentation.components.ProBadge
import com.mohamed.devz.feature.question.presentation.question_details.components.TagChip
import com.mohamed.devz.feature.question.presentation.view_questions.util.QuestionFeedUiModel
import com.mohamed.devz.feature.report.presentation.ReportMenu
import com.mohamed.devz.ui.components.DevzAvatar
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.ThemeMode
import com.mohamed.devz.ui.theme.extendedColors
import com.mohamed.devz.ui.theme.spacing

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
        accentBorder = question.isPinned,
    ) {
        Column(modifier = Modifier.padding(MaterialTheme.spacing.lg)) {
            if (question.isPinned) {
                CardMeta(
                    icon = Icons.Rounded.PushPin,
                    text = stringResource(R.string.feed_pinned),
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            AuthorRow(question = question, onAuthorClick = onAuthorClick, onReport = onReport)

            Spacer(modifier = Modifier.height(MaterialTheme.spacing.md))

            Text(
                text = question.title,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 25.sp,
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
                    maxLines = 3,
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
                    Text(
                        text = question.codeSnippet,
                        color = MaterialTheme.extendedColors.codeText,
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        fontFamily = FontFamily.Monospace,
                        textAlign = TextAlign.Start,
                        style = TextStyle(textDirection = TextDirection.Ltr),
                        modifier = Modifier.padding(MaterialTheme.spacing.md),
                        maxLines = 3
                    )
                }
            }

            if (question.tags.isNotEmpty()) {
                Spacer(modifier = Modifier.height(MaterialTheme.spacing.md))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    question.tags.forEach { tag -> TagChip(text = tag) }
                }
            }

            Spacer(Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.lg),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CardMeta(icon = Icons.Outlined.ThumbUp, text = question.likes.toString())
                CardMeta(icon = Icons.Outlined.ChatBubbleOutline, text = question.answers.toString())
                if (question.isEdited) {
                    CardMeta(
                        icon = Icons.Outlined.Edit,
                        text = question.editedTimeAgo?.let {
                            stringResource(R.string.feed_edited_with_time, it)
                        } ?: stringResource(R.string.feed_edited),
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = stringResource(R.string.feed_view_discussion),
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}

@Composable
private fun AuthorRow(
    question: QuestionFeedUiModel,
    onAuthorClick: () -> Unit,
    onReport: (() -> Unit)?,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .clip(MaterialTheme.shapes.small)
                .clickable(onClick = onAuthorClick),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DevzAvatar(
                imageUrl = question.authorAvatarUrl,
                name = question.authorName,
                size = 38.dp,
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = question.authorName,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    if (question.isAuthorPro) {
                        Spacer(modifier = Modifier.width(6.dp))
                        ProBadge()
                    }
                }
                Row {
                    Text(
                        text = "${question.timeAgo} · ",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = question.category,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        if (onReport != null) {
            ReportMenu(onReport = onReport)
        }
    }
}

/** Small icon + text pair used for counters and state labels on the card. */
@Composable
private fun CardMeta(
    icon: ImageVector,
    text: String,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = text,
            color = color,
            fontWeight = FontWeight.Medium,
            style = MaterialTheme.typography.bodySmall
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

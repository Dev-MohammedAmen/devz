package com.mohamed.devz.feature.profile.presentation.view_profile.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.R
import com.mohamed.devz.feature.profile.presentation.view_profile.util.ProfileQuestionUiModel
import com.mohamed.devz.feature.question.presentation.question_details.components.TagChip
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.components.IconLabel
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.extendedColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileQuestionCard(
    question: ProfileQuestionUiModel,
    onClick: () -> Unit
) {
    DevzSurfaceCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = question.title,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 16.sp,
                lineHeight = 23.sp,
                style = MaterialTheme.typography.titleLarge
            )

            if (question.tags.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    question.tags.forEach { tag -> TagChip(text = tag.trim()) }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text(
                    text = stringResource(R.string.profile_asked, question.timeAgo),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(1f),
                )
                IconLabel(icon = Icons.Outlined.ThumbUp, text = question.votes.toString())
                val isAnswered = question.answerCount > 0
                IconLabel(
                    icon = if (isAnswered) Icons.Rounded.Check else Icons.Outlined.ChatBubbleOutline,
                    text = pluralStringResource(R.plurals.feed_answers, question.answerCount, question.answerCount),
                    color = if (isAnswered) {
                        MaterialTheme.extendedColors.success
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                )
            }
        }
    }
}

@Preview
@Composable
private fun PreviewProfileQuestionCard() {
    DevzTheme {
        ProfileQuestionCard(
            question = ProfileQuestionUiModel(
                id = 1,
                title = "Implementing zero-copy serialization in Rust with rkyv for high-throughput messaging",
                timeAgo = "2 days ago",
                votes = 12,
                answerCount = 4,
                tags = listOf("rust", "serialization")
            ),
            onClick = {}
        )
    }
}

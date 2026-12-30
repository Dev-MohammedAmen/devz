package com.mohamed.devz.feature.profile.presentation.view_profile.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.R
import com.mohamed.devz.feature.profile.presentation.view_profile.util.ProfileAnswerUiModel
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.components.IconLabel
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.extendedColors

@Composable
fun ProfileAnswerCard(
    answer: ProfileAnswerUiModel,
    onClick: () -> Unit,
) {
    DevzSurfaceCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = answer.questionTitle,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 16.sp,
                lineHeight = 23.sp,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = answer.preview,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 21.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text(
                    text = stringResource(R.string.profile_answered, answer.timeAgo),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.weight(1f),
                )
                IconLabel(icon = Icons.Outlined.ThumbUp, text = answer.likes.toString())
                if (answer.isAccepted) {
                    IconLabel(
                        icon = Icons.Rounded.Check,
                        text = stringResource(R.string.profile_stat_accepted),
                        color = MaterialTheme.extendedColors.success,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun PrevAnswer() {
    DevzTheme {
        ProfileAnswerCard(
            answer = ProfileAnswerUiModel(
                id = 1,
                questionId = 1,
                questionTitle = "How do I make a sealed class for UI states?",
                preview = "I am trying to model loading, success, and error states in my app...",
                likes = 14,
                timeAgo = "2 hours ago",
                isAccepted = true
            ),
            onClick = { }
        )
    }
}

package com.mohamed.devz.feature.question.presentation.question_details.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.R
import com.mohamed.devz.feature.core.presentation.components.ProBadge
import com.mohamed.devz.feature.question.presentation.util.SyntaxLanguage
import com.mohamed.devz.feature.report.presentation.ReportMenu
import com.mohamed.devz.ui.components.DevzAvatar
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.motion.RollingText
import com.mohamed.devz.ui.motion.celebrate
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.extendedColors
import com.mohamed.devz.ui.theme.spacing

data class AnswerUiModel(
    val answerId: Int,
    val authorName: String,
    val avatarUrl: String,
    val authorAccountId: Int,
    val body: String,
    val isAccepted: Boolean,
    val likes: Int,
    val timeAgo: String,
    val isLiked: Boolean = false,
    val code: String? = null,
    val language: SyntaxLanguage = SyntaxLanguage.GENERIC,
    val isAuthorPro: Boolean = false,
)

@Composable
fun AnswerCard(
    answer: AnswerUiModel,
    isAcceptButtonVisible: Boolean,
    onVoteClick: () -> Unit = {},
    onAcceptClick: () -> Unit = {},
    onAuthorClick: () -> Unit = {},
    onReport: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val success = MaterialTheme.extendedColors.success

    DevzSurfaceCard(
        modifier = modifier.fillMaxWidth(),
        borderColor = if (answer.isAccepted) {
            success.copy(alpha = 0.45f)
        } else {
            MaterialTheme.colorScheme.outlineVariant
        },
    ) {
        Column(modifier = Modifier.padding(MaterialTheme.spacing.lg)) {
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
                    DevzAvatar(imageUrl = answer.avatarUrl, name = answer.authorName, size = 38.dp)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = answer.authorName,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.weight(1f, fill = false),
                            )
                            if (answer.isAuthorPro) {
                                Spacer(modifier = Modifier.width(6.dp))
                                ProBadge()
                            }
                        }
                        Text(
                            text = answer.timeAgo,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                if (answer.isAccepted) {
                    Spacer(Modifier.width(8.dp))
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(success.copy(alpha = 0.13f))
                            .padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = success,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = stringResource(R.string.details_accepted),
                            color = success,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }

                if (onReport != null) {
                    ReportMenu(onReport = onReport)
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = answer.body,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 14.sp,
                lineHeight = 23.sp,
                style = MaterialTheme.typography.bodyMedium
            )

            if (!answer.code.isNullOrBlank()) {
                Spacer(Modifier.height(12.dp))
                CodeBlock(code = answer.code, language = answer.language)
            }

            Spacer(Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    onClick = onVoteClick,
                    shape = RoundedCornerShape(50),
                    color = if (answer.isLiked) {
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerHigh
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            Icons.Default.KeyboardArrowUp,
                            contentDescription = if (answer.isLiked) {
                                stringResource(R.string.details_remove_upvote)
                            } else {
                                stringResource(R.string.details_upvote)
                            },
                            tint = if (answer.isLiked) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outline
                            },
                            modifier = Modifier
                                .size(18.dp)
                                .celebrate(answer.isLiked, MaterialTheme.colorScheme.primary)
                        )
                        RollingText(
                            text = answer.likes.toString(),
                            color = if (answer.isLiked) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outline
                            },
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                            ),
                        )
                    }
                }

                if (isAcceptButtonVisible && !answer.isAccepted) {
                    Surface(
                        onClick = onAcceptClick,
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                Icons.Default.CheckCircle,
                                contentDescription = stringResource(R.string.details_accept_answer_desc),
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResource(R.string.details_accept),
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewAnswerCard() {
    DevzTheme {
        AnswerCard(
            answer = AnswerUiModel(
                answerId = 0,
                authorName = "Author",
                avatarUrl = "",
                authorAccountId = 0,
                body = "Here is a detailed answer.",
                isAccepted = true,
                likes = 10,
                timeAgo = "1h"
            ),
            isAcceptButtonVisible = true
        )
    }
}

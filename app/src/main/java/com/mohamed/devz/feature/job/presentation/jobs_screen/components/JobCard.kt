package com.mohamed.devz.feature.job.presentation.jobs_screen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.mohamed.devz.feature.core.presentation.util.formatRelativeTime
import com.mohamed.devz.feature.core.presentation.util.formatTimestamp
import com.mohamed.devz.feature.job.presentation.jobs_screen.JobListingUiModel
import com.mohamed.devz.feature.job.presentation.util.jobTypeLabel
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.theme.DevzMono
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.ThemeMode

@Composable
fun JobCard(
    job: JobListingUiModel,
    onClick: () -> Unit,
    onCompanyClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    DevzSurfaceCard(
        modifier = modifier.fillMaxWidth(),
        onClick = onClick,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CompanyLogo(url = job.logoUrl, onClick = onCompanyClick)
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = job.title,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 16.sp,
                        lineHeight = 22.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(
                        text = job.companyName,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.clickable(onClick = onCompanyClick),
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Fact(text = jobTypeLabel(job.jobType))
                if (job.salaryRange.isNotBlank()) {
                    Fact(
                        text = job.salaryRange,
                        isMono = true,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                }
                if (job.createdAt.isNotBlank()) {
                    Spacer(modifier = Modifier.weight(0.01f))
                    Text(
                        text = formatRelativeTime(job.createdAt).ifEmpty { formatTimestamp(job.createdAt) },
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
    }
}

@Composable
private fun CompanyLogo(url: String, onClick: () -> Unit) {
    val modifier = Modifier
        .size(48.dp)
        .clip(MaterialTheme.shapes.medium)
        .clickable(onClick = onClick)
    if (url.isNotBlank()) {
        AsyncImage(
            model = url,
            contentDescription = null,
            modifier = modifier,
            contentScale = ContentScale.Crop,
        )
    } else {
        Box(
            modifier = modifier.background(MaterialTheme.colorScheme.surfaceContainerHigh),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                Icons.Filled.Business,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

/** One short fact about the job; figures use the mono face so ranges line up. */
@Composable
private fun Fact(text: String, modifier: Modifier = Modifier, isMono: Boolean = false) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        style = MaterialTheme.typography.bodySmall.copy(
            fontFamily = if (isMono) DevzMono else MaterialTheme.typography.bodySmall.fontFamily,
            fontWeight = FontWeight.Medium,
            // "$3k - $5k" has no letters to decide its direction; keep it left to right.
            textDirection = if (isMono) TextDirection.ContentOrLtr else TextDirection.Content,
        ),
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .padding(horizontal = 10.dp, vertical = 5.dp),
    )
}

private val previewJob = JobListingUiModel(
    id = 1,
    accountId = 1,
    companyName = "Acme Labs",
    title = "Senior Android Developer",
    salaryRange = "$80k - $120k",
    jobType = "full-time",
    createdAt = "2024-01-01T00:00:00Z",
)

@Preview
@Composable
private fun PreviewJobCardDark() {
    DevzTheme(themeMode = ThemeMode.DARK) {
        JobCard(job = previewJob, onClick = {})
    }
}

@Preview
@Composable
private fun PreviewJobCardLight() {
    DevzTheme(themeMode = ThemeMode.LIGHT) {
        JobCard(job = previewJob, onClick = {})
    }
}

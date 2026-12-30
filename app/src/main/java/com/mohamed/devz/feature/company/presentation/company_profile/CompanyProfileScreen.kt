package com.mohamed.devz.feature.company.presentation.company_profile

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.mohamed.devz.R
import com.mohamed.devz.feature.company.presentation.company_dashboard.CompanyJobUiModel
import com.mohamed.devz.feature.core.presentation.util.formatTimestamp
import com.mohamed.devz.ui.components.DevzFab
import com.mohamed.devz.ui.components.DevzLoader
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.components.DevzTabs
import com.mohamed.devz.ui.components.ErrorState
import com.mohamed.devz.ui.components.StatsCard
import com.mohamed.devz.ui.components.brandCanvas
import com.mohamed.devz.ui.motion.entrance
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.ThemeMode
import com.mohamed.devz.ui.theme.extendedColors

@Composable
fun CompanyProfileScreen(
    onJobClick: (Int) -> Unit,
    onPostJob: () -> Unit,
    modifier: Modifier = Modifier,
    navAccountId: Int? = null,
    navigateUp: () -> Unit,
    viewModel: CompanyProfileViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(navAccountId) {
        viewModel.onAction(CompanyProfileAction.SetTargetAccountId(navAccountId))
    }

    BackHandler { navigateUp() }

    CompanyProfileContent(
        state = uiState,
        onJobClick = onJobClick,
        onPostJob = onPostJob,
        onBack = navigateUp,
        onRefresh = { viewModel.onAction(CompanyProfileAction.Refresh) },
        onSelectTab = { viewModel.onAction(CompanyProfileAction.SelectTab(it)) },
        modifier = modifier,
    )
}

@Composable
fun CompanyProfileContent(
    state: CompanyProfileUiState,
    onJobClick: (Int) -> Unit,
    onPostJob: () -> Unit,
    onBack: () -> Unit,
    onRefresh: () -> Unit,
    onSelectTab: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .then(modifier),
    ) {
        when {
            state.isLoading -> {
                DevzLoader(modifier = Modifier.align(Alignment.Center))
            }

            state.error != null -> {
                ErrorState(
                    message = state.error?.asString() ?: stringResource(R.string.something_went_wrong),
                    onRetry = onRefresh,
                    retryLabel = stringResource(R.string.action_retry),
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    item {
                        CompanyHeader(
                            state = state,
                            onBack = onBack,
                        )
                    }

                    item {
                        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                            DevzTabs(
                                titles = listOf(
                                    stringResource(R.string.company_profile_tab_posted, state.postedJobs.size),
                                    stringResource(R.string.company_profile_tab_filled, state.filledJobs.size),
                                ),
                                selectedIndex = state.selectedTab,
                                onSelect = onSelectTab,
                            )
                        }
                    }

                    val currentJobs = if (state.selectedTab == 0) state.postedJobs else state.filledJobs
                    if (currentJobs.isEmpty()) {
                        item {
                            Text(
                                text = stringResource(
                                    if (state.selectedTab == 0) {
                                        R.string.company_profile_empty_posted
                                    } else {
                                        R.string.company_profile_empty_filled
                                    }
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            )
                        }
                    } else {
                        itemsIndexed(currentJobs, key = { _, it -> it.id }) { index, job ->
                            DevzSurfaceCard(
                                modifier = Modifier
                                    .animateItem()
                                    .entrance(index)
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp),
                                onClick = { onJobClick(job.id) },
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = job.title,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium,
                                            modifier = Modifier.weight(1f),
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        val isOpen = state.selectedTab == 0
                                        val chipColor = if (isOpen) {
                                            MaterialTheme.extendedColors.success
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        }
                                        Text(
                                            text = stringResource(
                                                if (isOpen) R.string.company_profile_open else R.string.company_profile_filled
                                            ),
                                            color = chipColor,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier
                                                .background(chipColor.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                                                .padding(horizontal = 8.dp, vertical = 3.dp),
                                        )
                                    }
                                    if (job.createdAt.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = formatTimestamp(job.createdAt),
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontSize = 11.sp,
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(80.dp)) }
                }
            }
        }

        if (state.isOwnProfile && !state.isLoading) {
            DevzFab(
                icon = Icons.Filled.Add,
                contentDescription = stringResource(R.string.company_profile_post_job),
                onClick = onPostJob,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp),
            )
        }
    }
}

private val LogoShape = RoundedCornerShape(26.dp)

@Composable
private fun CompanyHeader(
    state: CompanyProfileUiState,
    onBack: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    val gold = MaterialTheme.extendedColors.pro
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .brandCanvas(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 8.dp),
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.company_profile_back),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(LogoShape)
                        .background(MaterialTheme.colorScheme.surfaceContainer)
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, LogoShape),
                    contentAlignment = Alignment.Center,
                ) {
                    if (state.logoUrl.isNotBlank()) {
                        AsyncImage(
                            model = state.logoUrl,
                            contentDescription = null,
                            modifier = Modifier
                                .size(96.dp)
                                .clip(LogoShape),
                            contentScale = ContentScale.Crop,
                        )
                    } else {
                        Icon(
                            Icons.Filled.Business,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(40.dp),
                        )
                    }
                }
                if (state.isVerified) {
                    Box(
                        modifier = Modifier
                            .offset(x = 8.dp, y = 8.dp)
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(gold)
                            .border(2.dp, MaterialTheme.colorScheme.background, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            Icons.Filled.Check,
                            contentDescription = stringResource(R.string.company_profile_verified),
                            tint = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = state.companyName,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                )
            }

            if (state.industry.isNotBlank() || state.location.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = listOf(state.industry, state.location)
                        .filter { it.isNotBlank() }
                        .joinToString(" \u00b7 "),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                )
            }

            val summary = state.bio.ifBlank { state.description }
            if (summary.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = summary,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    textAlign = TextAlign.Center,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            if (state.website.isNotBlank() || state.twitterUrl.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (state.website.isNotBlank()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable {
                                uriHandler.openUri(normalizeUrl(state.website))
                            },
                        ) {
                            Icon(
                                Icons.Filled.Language,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = stringResource(R.string.company_profile_website),
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                            )
                        }
                    }
                    if (state.twitterUrl.isNotBlank()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable {
                                uriHandler.openUri(normalizeUrl(state.twitterUrl))
                            },
                        ) {
                            Icon(
                                Icons.Filled.AlternateEmail,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = stringResource(R.string.company_profile_twitter),
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            StatsCard(
                stats = listOf(
                    stringResource(R.string.company_profile_stat_jobs) to state.totalJobs.toString(),
                    stringResource(R.string.company_profile_stat_applicants) to state.totalApplicants.toString(),
                    stringResource(R.string.company_profile_stat_filled) to state.filledJobs.size.toString(),
                ),
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

private fun normalizeUrl(url: String): String {
    return if (url.startsWith("http://") || url.startsWith("https://")) url else "https://$url"
}

@Preview
@Composable
private fun PreviewCompanyProfileDark() {
    DevzTheme(themeMode = ThemeMode.DARK) {
        CompanyProfileContent(
            state = CompanyProfileUiState(
                companyName = "Acme Labs",
                description = "Building awesome developer tools since 2021.",
                location = "Amman, Jordan",
                industry = "Software",
                website = "https://acme.dev",
                isVerified = true,
                isOwnProfile = true,
                postedJobs = listOf(
                    CompanyJobUiModel(
                        id = 1,
                        title = "Senior Android Developer",
                        status = "approved",
                        createdAt = "2024-01-01T00:00:00Z",
                    )
                ),
                totalJobs = 1,
                totalApplicants = 5,
                selectedTab = 0,
                isLoading = false,
            ),
            onJobClick = {},
            onPostJob = {},
            onBack = {},
            onRefresh = {},
            onSelectTab = {},
        )
    }
}

@Preview
@Composable
private fun PreviewCompanyProfileLight() {
    DevzTheme(themeMode = ThemeMode.LIGHT) {
        CompanyProfileContent(
            state = CompanyProfileUiState(
                companyName = "Acme Labs",
                description = "Building awesome developer tools since 2021.",
                location = "Amman, Jordan",
                industry = "Software",
                website = "https://acme.dev",
                isVerified = true,
                isOwnProfile = true,
                postedJobs = listOf(
                    CompanyJobUiModel(
                        id = 1,
                        title = "Senior Android Developer",
                        status = "approved",
                        createdAt = "2024-01-01T00:00:00Z",
                    )
                ),
                totalJobs = 1,
                totalApplicants = 5,
                selectedTab = 0,
                isLoading = false,
            ),
            onJobClick = {},
            onPostJob = {},
            onBack = {},
            onRefresh = {},
            onSelectTab = {},
        )
    }
}
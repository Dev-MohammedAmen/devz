package com.mohamed.devz.feature.job.presentation.jobs_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WorkOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.mohamed.devz.R
import com.mohamed.devz.feature.core.presentation.components.DevzBrandHeader
import com.mohamed.devz.feature.job.presentation.jobs_screen.components.JobCard
import com.mohamed.devz.ui.components.DevzChip
import com.mohamed.devz.ui.components.EmptyState
import com.mohamed.devz.ui.components.ErrorState
import com.mohamed.devz.ui.components.ListSkeleton
import com.mohamed.devz.ui.motion.entrance
import com.mohamed.devz.ui.theme.spacing

private val FILTER_OPTIONS = listOf(
    null to R.string.jobs_filter_all,
    "full-time" to R.string.jobtype_full_time,
    "part-time" to R.string.jobtype_part_time,
    "remote" to R.string.jobtype_remote,
)

@Composable
fun JobsScreen(
    onJobClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: JobsViewModel = hiltViewModel(),
    onCompanyClick: (Int) -> Unit = {},
) {
    val uiState by viewModel.uiState.collectAsState()

    JobsContent(
        state = uiState,
        onJobClick = onJobClick,
        onCompanyClick = onCompanyClick,
        onFilterSelected = { viewModel.onAction(JobsAction.FilterByType(it)) },
        onRefresh = { viewModel.onAction(JobsAction.Refresh) },
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobsContent(
    state: JobsState,
    onJobClick: (Int) -> Unit,
    onCompanyClick: (Int) -> Unit,
    onFilterSelected: (String?) -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        DevzBrandHeader()

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(FILTER_OPTIONS) { (type, labelRes) ->
                DevzChip(
                    label = stringResource(labelRes),
                    selected = state.selectedFilter == type,
                    onClick = { onFilterSelected(type) },
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        when {
            state.isLoading -> ListSkeleton()

            state.error != null -> {
                ErrorState(
                    message = state.error?.asString() ?: stringResource(R.string.something_went_wrong),
                    onRetry = onRefresh,
                    retryLabel = stringResource(R.string.action_retry),
                )
            }

            state.filteredJobs.isEmpty() -> {
                EmptyState(
                    icon = Icons.Filled.WorkOff,
                    title = stringResource(R.string.jobs_empty_title),
                    message = stringResource(R.string.jobs_empty_message),
                    command = "devz jobs --open",
                )
            }

            else -> {
                val pullRefreshState = rememberPullToRefreshState()
                PullToRefreshBox(
                    isRefreshing = state.isRefreshing,
                    onRefresh = onRefresh,
                    state = pullRefreshState,
                    modifier = Modifier.fillMaxSize(),
                    indicator = {
                        PullToRefreshDefaults.Indicator(
                            modifier = Modifier.align(Alignment.TopCenter),
                            isRefreshing = state.isRefreshing,
                            state = pullRefreshState,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    },
                ) {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = MaterialTheme.spacing.bottomBar),
                    ) {
                        itemsIndexed(state.filteredJobs, key = { _, job -> job.id }) { index, job ->
                            JobCard(
                                job = job,
                                onClick = { onJobClick(job.id) },
                                onCompanyClick = { onCompanyClick(job.accountId) },
                                modifier = Modifier.animateItem().entrance(index),
                            )
                        }
                    }
                }
            }
        }
    }
}

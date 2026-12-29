package com.mohamed.devz.feature.admin.presentation.admin_dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Block
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.mohamed.devz.R
import com.mohamed.devz.feature.admin.presentation.admin_dashboard.components.StatCard
import com.mohamed.devz.ui.components.DevzLoader
import com.mohamed.devz.ui.components.DevzSurfaceCard
import com.mohamed.devz.ui.components.DevzTopBar
import com.mohamed.devz.ui.components.IconTile
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.ThemeMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    onNavigateToUsers: () -> Unit,
    onNavigateToQuestions: () -> Unit,
    onNavigateToAnswers: () -> Unit,
    onNavigateToAnnouncements: () -> Unit,
    onNavigateToJobs: () -> Unit = {},
    onNavigateToCompanies: () -> Unit = {},
    onNavigateToReports: () -> Unit = {},
    onNavigateUp: () -> Unit,
    viewModel: AdminDashboardViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    AdminDashboardContent(
        state = uiState,
        onNavigateToUsers = onNavigateToUsers,
        onNavigateToQuestions = onNavigateToQuestions,
        onNavigateToAnswers = onNavigateToAnswers,
        onNavigateToAnnouncements = onNavigateToAnnouncements,
        onNavigateToJobs = onNavigateToJobs,
        onNavigateToCompanies = onNavigateToCompanies,
        onNavigateToReports = onNavigateToReports,
        onNavigateUp = onNavigateUp,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardContent(
    state: AdminDashboardState,
    onNavigateToUsers: () -> Unit,
    onNavigateToQuestions: () -> Unit,
    onNavigateToAnswers: () -> Unit,
    onNavigateToAnnouncements: () -> Unit,
    onNavigateToJobs: () -> Unit = {},
    onNavigateToCompanies: () -> Unit = {},
    onNavigateToReports: () -> Unit = {},
    onNavigateUp: () -> Unit,
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            DevzTopBar(
                title = stringResource(R.string.profile_admin_panel),
                onNavigateUp = onNavigateUp,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (state.isLoading) {
                DevzLoader(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    StatCard(
                        label = stringResource(R.string.admin_stat_users),
                        value = "${state.totalUsers}",
                        icon = Icons.Outlined.Group,
                        modifier = Modifier.weight(1f),
                    )
                    StatCard(
                        label = stringResource(R.string.admin_stat_questions),
                        value = "${state.totalQuestions}",
                        icon = Icons.AutoMirrored.Outlined.HelpOutline,
                        modifier = Modifier.weight(1f),
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    StatCard(
                        label = stringResource(R.string.admin_stat_answers),
                        value = "${state.totalAnswers}",
                        icon = Icons.Outlined.Forum,
                        modifier = Modifier.weight(1f),
                    )
                    StatCard(
                        label = stringResource(R.string.admin_stat_banned),
                        value = "${state.bannedUsers}",
                        icon = Icons.Outlined.Block,
                        accent = MaterialTheme.colorScheme.error,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            AdminMenuItem(
                icon = Icons.Outlined.Group,
                label = stringResource(R.string.admin_menu_users),
                onClick = onNavigateToUsers,
            )
            AdminMenuItem(
                icon = Icons.AutoMirrored.Outlined.HelpOutline,
                label = stringResource(R.string.admin_menu_questions),
                onClick = onNavigateToQuestions,
            )
            AdminMenuItem(
                icon = Icons.Outlined.Forum,
                label = stringResource(R.string.admin_menu_answers),
                onClick = onNavigateToAnswers,
            )
            AdminMenuItem(
                icon = Icons.Outlined.Campaign,
                label = stringResource(R.string.admin_menu_announcements),
                onClick = onNavigateToAnnouncements,
            )
            AdminMenuItem(
                icon = Icons.Outlined.WorkOutline,
                label = stringResource(R.string.admin_menu_jobs),
                onClick = onNavigateToJobs,
            )
            AdminMenuItem(
                icon = Icons.Outlined.Business,
                label = stringResource(R.string.admin_menu_companies),
                onClick = onNavigateToCompanies,
            )
            AdminMenuItem(
                icon = Icons.Outlined.Flag,
                label = stringResource(R.string.admin_menu_reports),
                onClick = onNavigateToReports,
            )
        }
    }
}

@Composable
private fun AdminMenuItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
) {
    DevzSurfaceCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconTile(icon = icon)
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = label,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.outline,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewAdminDashboardDark() {
    DevzTheme(themeMode = ThemeMode.DARK) {
        AdminDashboardContent(
            state = AdminDashboardState(
                totalUsers = 120,
                totalQuestions = 340,
                totalAnswers = 890,
                bannedUsers = 3,
                isLoading = false,
            ),
            onNavigateToUsers = {},
            onNavigateToQuestions = {},
            onNavigateToAnswers = {},
            onNavigateToAnnouncements = {},
            onNavigateUp = {},
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewAdminDashboardLight() {
    DevzTheme(themeMode = ThemeMode.LIGHT) {
        AdminDashboardContent(
            state = AdminDashboardState(
                totalUsers = 120,
                totalQuestions = 340,
                totalAnswers = 890,
                bannedUsers = 3,
                isLoading = false,
            ),
            onNavigateToUsers = {},
            onNavigateToQuestions = {},
            onNavigateToAnswers = {},
            onNavigateToAnnouncements = {},
            onNavigateUp = {},
        )
    }
}
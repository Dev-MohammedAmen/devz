package com.mohamed.devz.navigation.components.home

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mohamed.devz.feature.company.presentation.company_dashboard.CompanyDashboardScreen
import com.mohamed.devz.feature.company.presentation.company_dashboard.CompanyDashboardState
import com.mohamed.devz.feature.company.presentation.company_dashboard.CompanyDashboardViewModel
import com.mohamed.devz.feature.job.presentation.jobs_screen.JobsScreen
import com.mohamed.devz.feature.notification.presentation.NotificationType
import com.mohamed.devz.feature.notification.presentation.NotificationUiModel
import com.mohamed.devz.feature.notification.presentation.NotificationsScreen
import com.mohamed.devz.feature.profile.presentation.view_profile.ProfileScreen
import com.mohamed.devz.feature.question.presentation.view_questions.ViewQuestionsScreen
import com.mohamed.devz.ui.components.DevzLoader
import com.mohamed.devz.ui.components.brandCanvas
import com.mohamed.devz.ui.motion.fadeThroughEnter
import com.mohamed.devz.ui.motion.fadeThroughExit
import com.mohamed.devz.ui.motion.rememberHideOnScrollState
import com.mohamed.devz.ui.motion.sharedAxisEnter
import com.mohamed.devz.ui.motion.sharedAxisExit
import com.mohamed.devz.ui.motion.sharedLogo
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.DevzTheme

@Composable
fun HomeScreen(
    navigateToQuestionDetails: (Int) -> Unit,
    navigateToAddEditQuestion: (Int?) -> Unit,
    navigateToEditProfile: () -> Unit,
    navigateToProfile: (Int) -> Unit,
    navigateToJobDetail: (Int) -> Unit,
    navigateToCompanyJobDetail: (Int) -> Unit = {},
    navigateToPostJob: () -> Unit = {},
    onLogout: () -> Unit,
    modifier: Modifier = Modifier,
    switchToProfileTab: Boolean = false,
    profileRefreshCounter: Int = 0,
    navigateToAdminDashboard: () -> Unit = {},
    navigateToSettings: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val selectedIndex by viewModel.selectedIndex.collectAsStateWithLifecycle()
    val currentAccountId by viewModel.currentAccountId.collectAsStateWithLifecycle()
    val accountType by viewModel.accountType.collectAsStateWithLifecycle()
    val unreadCount by viewModel.unreadCount.collectAsStateWithLifecycle()

    val companyViewModel: CompanyDashboardViewModel? =
        if (accountType == "company") hiltViewModel() else null
    val companyUiState: CompanyDashboardState? =
        companyViewModel?.let { it.uiState.collectAsStateWithLifecycle().value }

    val isHomeLoading = accountType == null ||
        (accountType == "company" && (companyUiState == null || companyUiState.isLoading))

    LaunchedEffect(switchToProfileTab) {
        if (switchToProfileTab) {
            viewModel.onSelectedIndexChange(TAB_PROFILE)
        }
    }

    val shell = when {
        isHomeLoading -> HomeShell.LOADING
        accountType == "company" -> HomeShell.COMPANY
        else -> HomeShell.DEVELOPER
    }

    AnimatedContent(
        targetState = shell,
        transitionSpec = { fadeThroughEnter() togetherWith fadeThroughExit() },
        modifier = Modifier.fillMaxSize(),
        label = "homeShell",
    ) { target ->
        when (target) {
            HomeShell.LOADING -> Box(
                modifier = Modifier.fillMaxSize().then(modifier),
                contentAlignment = Alignment.Center,
            ) {
                DevzLoader(modifier = Modifier.sharedLogo(), size = 76.dp)
            }

            HomeShell.COMPANY -> companyViewModel?.let { dashboardViewModel ->
                CompanyDashboardScreen(
                    onPostJob = navigateToPostJob,
                    onJobClick = navigateToCompanyJobDetail,
                    onLogout = onLogout,
                    modifier = modifier,
                    viewModel = dashboardViewModel,
                )
            }

            HomeShell.DEVELOPER -> HomeContent(
                    selectedIndex = selectedIndex,
                    currentAccountId = currentAccountId,
                    unreadCount = unreadCount,
                    modifier = modifier,
                    refreshTrigger = profileRefreshCounter,
                    onTabSelected = viewModel::onSelectedIndexChange,
                    onUnreadChanged = viewModel::refreshUnreadCount,
                    onBackToFeed = { viewModel.onSelectedIndexChange(TAB_FEED) },
                    onAddQuestion = { navigateToAddEditQuestion(null) },
                    onQuestionClick = navigateToQuestionDetails,
                    onAuthorClick = { accountId ->
                        if (accountId == currentAccountId) {
                            viewModel.onSelectedIndexChange(TAB_PROFILE)
                        } else {
                            navigateToProfile(accountId)
                        }
                    },
                    onNotificationClick = { notification ->
                        if (notification.type == NotificationType.FOLLOWER) {
                            navigateToProfile(notification.actorId)
                        } else {
                            navigateToQuestionDetails(notification.questionId)
                        }
                    },
                    onJobClick = navigateToJobDetail,
                    onCompanyClick = navigateToProfile,
                    onProfileClick = { accountId ->
                        if (accountId == currentAccountId) {
                            viewModel.onSelectedIndexChange(TAB_PROFILE)
                        } else {
                            navigateToProfile(accountId)
                        }
                    },
                    onEditProfile = navigateToEditProfile,
                    onAdminPanelClick = navigateToAdminDashboard,
                    onSettingsClick = navigateToSettings,
                )
        }
    }
}

/** What Home shows once it knows who is signed in. */
private enum class HomeShell { LOADING, COMPANY, DEVELOPER }

@Composable
fun HomeContent(
    selectedIndex: Int,
    currentAccountId: Int,
    unreadCount: Int,
    modifier: Modifier = Modifier,
    refreshTrigger: Int = 0,
    onTabSelected: (Int) -> Unit,
    onUnreadChanged: () -> Unit,
    onBackToFeed: () -> Unit,
    onAddQuestion: () -> Unit,
    onQuestionClick: (Int) -> Unit,
    onAuthorClick: (Int) -> Unit,
    onNotificationClick: (NotificationUiModel) -> Unit,
    onJobClick: (Int) -> Unit,
    onCompanyClick: (Int) -> Unit,
    onProfileClick: (Int) -> Unit,
    onEditProfile: () -> Unit,
    onAdminPanelClick: () -> Unit,
    onSettingsClick: () -> Unit,
) {
    var isFullScreenImage by remember { mutableStateOf(false) }
    var isDialogOpen by remember { mutableStateOf(false) }

    val barScroll = rememberHideOnScrollState()
    LaunchedEffect(selectedIndex) { barScroll.show() }

    BackHandler(enabled = selectedIndex != TAB_FEED) {
        onBackToFeed()
    }

    Box(modifier = Modifier.fillMaxSize().brandCanvas().then(modifier)) {
        // Tabs draw behind the bar and reserve room for it at the end of their lists,
        // so hiding the bar never shifts the content.
        AnimatedContent(
            targetState = selectedIndex,
            transitionSpec = {
                val forward = targetState > initialState
                sharedAxisEnter(forward) togetherWith sharedAxisExit(forward)
            },
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(barScroll.connection),
            label = "homeTabs",
        ) { tab ->
            when (tab) {
                TAB_FEED -> ViewQuestionsScreen(
                    onQuestionClick = onQuestionClick,
                    onAuthorClick = onAuthorClick,
                )

                TAB_NOTIFICATIONS -> NotificationsScreen(
                    onNotificationClick = onNotificationClick,
                    onUnreadChanged = onUnreadChanged,
                )

                TAB_JOBS -> JobsScreen(
                    onJobClick = onJobClick,
                    onCompanyClick = onCompanyClick,
                )

                TAB_PROFILE -> ProfileScreen(
                    onEditProfile = onEditProfile,
                    onQuestionClick = onQuestionClick,
                    onAnswerClick = onQuestionClick,
                    onJobClick = onJobClick,
                    refreshTrigger = refreshTrigger,
                    onFullScreenChanged = { isFullScreenImage = it },
                    onDialogVisibilityChanged = { isDialogOpen = it },
                    onAdminPanelClick = onAdminPanelClick,
                    onSettingsClick = onSettingsClick,
                    onProfileClick = onProfileClick,
                    navigateUp = onBackToFeed,
                )
            }
        }

        AnimatedVisibility(
            visible = !isFullScreenImage && !isDialogOpen,
            modifier = Modifier.align(Alignment.BottomCenter),
            enter = slideInVertically(tween(DevzMotion.MEDIUM, easing = DevzMotion.Enter)) { it } +
                fadeIn(tween(DevzMotion.MEDIUM)),
            exit = slideOutVertically(tween(DevzMotion.MEDIUM, easing = DevzMotion.Exit)) { it } +
                fadeOut(tween(DevzMotion.MEDIUM)),
        ) {
            HomeBottomBar(
                selectedIndex = selectedIndex,
                unreadCount = unreadCount,
                onTabSelected = onTabSelected,
                onAddQuestion = onAddQuestion,
                modifier = Modifier.graphicsLayer { translationY = size.height * barScroll.hiddenFraction },
            )
        }
    }
}

@Preview
@Composable
private fun PreviewHomeScreen() {
    DevzTheme {
        HomeContent(
            selectedIndex = 0,
            currentAccountId = 1,
            unreadCount = 3,
            onTabSelected = {},
            onUnreadChanged = {},
            onBackToFeed = {},
            onAddQuestion = {},
            onQuestionClick = {},
            onAuthorClick = {},
            onNotificationClick = {},
            onJobClick = {},
            onCompanyClick = {},
            onProfileClick = {},
            onEditProfile = {},
            onAdminPanelClick = {},
            onSettingsClick = {},
        )
    }
}
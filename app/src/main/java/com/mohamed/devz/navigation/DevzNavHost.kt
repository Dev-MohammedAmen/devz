package com.mohamed.devz.navigation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.mohamed.devz.PendingDeepLink
import com.mohamed.devz.feature.admin.presentation.admin_dashboard.AdminDashboardScreen
import com.mohamed.devz.feature.admin.presentation.manage_announcements.ManageAnnouncementsScreen
import com.mohamed.devz.feature.admin.presentation.manage_answers.ManageAnswersScreen
import com.mohamed.devz.feature.admin.presentation.manage_companies.ManageCompaniesScreen
import com.mohamed.devz.feature.admin.presentation.manage_jobs.ManageJobsScreen
import com.mohamed.devz.feature.admin.presentation.manage_questions.ManageQuestionsScreen
import com.mohamed.devz.feature.admin.presentation.manage_reports.ManageReportsScreen
import com.mohamed.devz.feature.admin.presentation.manage_users.ManageUsersScreen
import com.mohamed.devz.feature.authentication.presentation.AuthScreen
import com.mohamed.devz.feature.authentication.presentation.BannedScreen
import com.mohamed.devz.feature.company.presentation.PendingApprovalScreen
import com.mohamed.devz.feature.company.presentation.company_job_detail.CompanyJobDetailScreen
import com.mohamed.devz.feature.company.presentation.company_profile.ProfileHostScreen
import com.mohamed.devz.feature.job.presentation.job_detail.JobDetailScreen
import com.mohamed.devz.feature.job.presentation.post_job.PostJobScreen
import com.mohamed.devz.feature.onboarding.presentation.OnboardingScreen
import com.mohamed.devz.feature.profile.presentation.edit_profile.EditProfileScreen
import com.mohamed.devz.feature.question.presentation.add_edit_question.AddEditQuestionScreen
import com.mohamed.devz.feature.question.presentation.question_details.QuestionDetailScreen
import com.mohamed.devz.feature.settings.presentation.SettingsScreen
import com.mohamed.devz.feature.splash.presentation.SplashScreen
import com.mohamed.devz.navigation.components.home.HomeScreen
import com.mohamed.devz.navigation.components.home.HomeViewModel
import com.mohamed.devz.ui.motion.LocalDestinationScope
import com.mohamed.devz.ui.motion.LocalSharedTransitionScope
import kotlinx.coroutines.flow.StateFlow

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun DevzNavHost(
    modifier: Modifier = Modifier,
    pendingDeepLink: StateFlow<PendingDeepLink?>,
    onDeepLinkHandled: () -> Unit,
) {
    val navController = rememberNavController()
    var profileRefreshCounter by remember { mutableIntStateOf(0) }

    SharedTransitionLayout(modifier = Modifier.fillMaxSize()) {
        CompositionLocalProvider(LocalSharedTransitionScope provides this) {
            NavHost(
                navController = navController,
                startDestination = Route.Splash,
                modifier = Modifier
                    .fillMaxSize(),
                enterTransition = { devzEnter() },
                exitTransition = { devzExit() },
                popEnterTransition = { devzPopEnter() },
                popExitTransition = { devzPopExit() },
            ) {
                composable<Route.Splash> {
                    CompositionLocalProvider(LocalDestinationScope provides this) {
                        SplashScreen(
                            navigateToOnboarding = {
                                navController.apply { popBackStack(); navigate(Route.Onboarding) }
                            },
                            navigateToAuth = {
                                navController.apply { popBackStack(); navigate(Route.Auth) }
                            },
                            navigateToHome = {
                                navController.apply { popBackStack(); navigate(Route.Home) }
                            },
                            navigateToBanned = {
                                navController.apply { popBackStack(); navigate(Route.Banned) }
                            },
                            modifier = modifier
                        )
                    }
                }
                composable<Route.Onboarding> {
                    OnboardingScreen(
                        onFinish = {
                            navController.apply {
                                popBackStack()
                                navigate(Route.Auth)
                            }
                        },
                        modifier = modifier
                    )
                }
                composable<Route.Auth> {
                    CompositionLocalProvider(LocalDestinationScope provides this) {
                        AuthScreen(
                            onLoginSuccess = {
                                navController.apply {
                                    popBackStack()
                                    navigate(Route.Home)
                                }
                            },
                            onRegisterSuccess = {
                                navController.apply {
                                    popBackStack()
                                    navigate(Route.Home)
                                }
                            },
                            onCompanyRegisterSuccess = {
                                navController.apply {
                                    popBackStack()
                                    navigate(Route.PendingApproval)
                                }
                            },
                            onBanned = {
                                navController.apply {
                                    popBackStack()
                                    navigate(Route.Banned)
                                }
                            },
                            modifier = modifier
                        )
                    }
                }
                composable<Route.Home> { backStackEntry ->
                    val switchToProfileTab by backStackEntry
                        .savedStateHandle
                        .getStateFlow("switchToProfileTab", false)
                        .collectAsState()

                    val pendingLink by pendingDeepLink.collectAsState()
                    LaunchedEffect(pendingLink) {
                        val link = pendingLink ?: return@LaunchedEffect
                        when {
                            link.reportId != null -> navController.navigate(Route.ManageReports)
                            link.actorId != null -> navController.navigate(Route.Profile(link.actorId))
                            link.questionId != null -> navController.navigate(Route.QuestionDetails(link.questionId))
                            link.jobId != null -> navController.navigate(Route.JobDetail(link.jobId))
                        }
                        onDeepLinkHandled()
                    }

                    CompositionLocalProvider(LocalDestinationScope provides this) {
                        HomeScreen(
                            navigateToQuestionDetails = { id ->
                                navController.navigate(Route.QuestionDetails(id))
                            },
                            navigateToAddEditQuestion = { id ->
                                navController.navigate(Route.AddEditQuestion(id))
                            },
                            navigateToEditProfile = {
                                navController.navigate(Route.EditProfile)
                            },
                            navigateToProfile = { accountId ->
                                navController.navigate(Route.Profile(accountId))
                            },
                            navigateToJobDetail = { jobId ->
                                navController.navigate(Route.JobDetail(jobId))
                            },
                            navigateToCompanyJobDetail = { jobId ->
                                navController.navigate(Route.CompanyJobDetail(jobId))
                            },
                            navigateToPostJob = {
                                navController.navigate(Route.PostJob)
                            },
                            onLogout = {
                                navController.apply {
                                    popBackStack()
                                    navigate(Route.Auth)
                                }
                            },
                            switchToProfileTab = switchToProfileTab,
                            profileRefreshCounter = profileRefreshCounter,
                            navigateToAdminDashboard = {
                                navController.navigate(Route.AdminDashboard)
                            },
                            navigateToSettings = {
                                navController.navigate(Route.Settings)
                            },
                            modifier = modifier
                        )
                    }
                    if (switchToProfileTab) {
                        backStackEntry.savedStateHandle.remove<Boolean>("switchToProfileTab")
                    }
                }
                composable<Route.JobDetail> {
                    val id = it.toRoute<Route.JobDetail>().id
                    JobDetailScreen(
                        jobId = id,
                        navigateUp = { navController.navigateUp() },
                        onProfileClick = { accountId ->
                            navController.navigate(Route.Profile(accountId))
                        },
                        modifier = modifier
                    )
                }
                composable<Route.QuestionDetails> {
                    val id = it.toRoute<Route.QuestionDetails>().id
                    val homeEntry = remember(it) {
                        navController.getBackStackEntry(Route.Home)
                    }
                    val homeViewModel: HomeViewModel = hiltViewModel(homeEntry)
                    val currentAccountId by homeViewModel.currentAccountId.collectAsState()

                    QuestionDetailScreen(
                        questionId = id,
                        navigateUp = { navController.navigateUp() },
                        onEditQuestion = { questionId ->
                            navController.navigate(Route.AddEditQuestion(questionId))
                        },
                        onNavigateToProfile = { targetId ->
                            if (targetId == currentAccountId && currentAccountId != 0) {
                                homeEntry.savedStateHandle["switchToProfileTab"] = true
                                navController.popBackStack(route = Route.Home, inclusive = false)
                            } else {
                                navController.navigate(Route.Profile(targetId))
                            }
                        },
                        modifier = modifier
                    )
                }
                composable<Route.AddEditQuestion> {
                    val id = it.toRoute<Route.AddEditQuestion>().id

                    AddEditQuestionScreen(
                        questionId = id,
                        navigateUp = { navController.navigateUp() },
                        modifier = modifier
                    )
                }
                composable<Route.EditProfile> {
                    EditProfileScreen(
                        navigateUp = {
                            profileRefreshCounter++
                            navController.navigateUp()
                        },
                        modifier = modifier
                    )
                }
                composable<Route.Settings> {
                    SettingsScreen(
                        onNavigateUp = { navController.navigateUp() },
                        onLogout = {
                            navController.apply {
                                popBackStack()
                                navigate(Route.Auth)
                            }
                        },
                        modifier = modifier
                    )
                }
                composable<Route.Profile> {
                    val accountId = it.toRoute<Route.Profile>().accountId
                    ProfileHostScreen(
                        navAccountId = accountId,
                        onEditProfile = {},
                        onQuestionClick = { id -> navController.navigate(Route.QuestionDetails(id)) },
                        onAnswerClick = { id -> navController.navigate(Route.QuestionDetails(id)) },
                        onProfileClick = { id -> navController.navigate(Route.Profile(id)) },
                        onJobClick = { id -> navController.navigate(Route.JobDetail(id)) },
                        onPostJob = { navController.navigate(Route.PostJob) },
                        navigateUp = { navController.navigateUp() },
                        modifier = modifier
                    )
                }
                composable<Route.AdminDashboard> {
                    AdminDashboardScreen(
                        onNavigateToUsers = { navController.navigate(Route.ManageUsers) },
                        onNavigateToQuestions = { navController.navigate(Route.ManageQuestions) },
                        onNavigateToAnswers = { navController.navigate(Route.ManageAnswers) },
                        onNavigateToAnnouncements = { navController.navigate(Route.ManageAnnouncements) },
                        onNavigateToJobs = { navController.navigate(Route.ManageJobs) },
                        onNavigateToCompanies = { navController.navigate(Route.ManageCompanies) },
                        onNavigateToReports = { navController.navigate(Route.ManageReports) },
                        onNavigateUp = { navController.navigateUp() },
                    )
                }
                composable<Route.ManageUsers> {
                    ManageUsersScreen(
                        onNavigateUp = { navController.navigateUp() },
                        onUserClick = { navController.navigate(Route.Profile(it)) },
                    )
                }
                composable<Route.ManageQuestions> {
                    ManageQuestionsScreen(
                        onNavigateUp = { navController.navigateUp() },
                        onQuestionClick = { navController.navigate(Route.QuestionDetails(it)) },
                    )
                }
                composable<Route.ManageAnswers> {
                    ManageAnswersScreen(
                        onNavigateUp = { navController.navigateUp() },
                        onAnswerClick = { navController.navigate(Route.QuestionDetails(it)) },
                    )
                }
                composable<Route.ManageAnnouncements> {
                    ManageAnnouncementsScreen(
                        onNavigateUp = { navController.navigateUp() },
                    )
                }
                composable<Route.PendingApproval> {
                    PendingApprovalScreen(
                        onGoToHome = {
                            navController.apply {
                                popBackStack()
                                navigate(Route.Home)
                            }
                        },
                        modifier = modifier,
                    )
                }
                composable<Route.PostJob> {
                    PostJobScreen(
                        navigateUp = { navController.navigateUp() },
                        onPostSuccess = { navController.navigateUp() },
                        modifier = modifier,
                    )
                }
                composable<Route.ManageJobs> {
                    ManageJobsScreen(
                        onNavigateUp = { navController.navigateUp() },
                        onCompanyClick = { accountId ->
                            navController.navigate(Route.Profile(accountId))
                        },
                        onJobClick = { jobId ->
                            navController.navigate(Route.JobDetail(jobId))
                        },
                    )
                }
                composable<Route.ManageCompanies> {
                    ManageCompaniesScreen(
                        onNavigateUp = { navController.navigateUp() },
                        onCompanyClick = { accountId ->
                            navController.navigate(Route.Profile(accountId))
                        },
                    )
                }
                composable<Route.ManageReports> {
                    ManageReportsScreen(
                        onNavigateUp = { navController.navigateUp() },
                    )
                }
                composable<Route.CompanyJobDetail> {
                    val id = it.toRoute<Route.CompanyJobDetail>().id
                    CompanyJobDetailScreen(
                        jobId = id,
                        navigateUp = { navController.navigateUp() },
                        onProfileClick = { accountId ->
                            navController.navigate(Route.Profile(accountId))
                        },
                        modifier = modifier,
                    )
                }
                composable<Route.Banned> {
                    BannedScreen()
                }
            }
        }
    }
}

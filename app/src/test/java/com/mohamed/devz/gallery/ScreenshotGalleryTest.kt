package com.mohamed.devz.gallery

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import com.github.takahirom.roborazzi.captureRoboImage
import com.mohamed.devz.feature.admin.presentation.admin_dashboard.AdminDashboardContent
import com.mohamed.devz.feature.admin.presentation.admin_dashboard.AdminDashboardState
import com.mohamed.devz.feature.admin.presentation.manage_announcements.ManageAnnouncementsContent
import com.mohamed.devz.feature.admin.presentation.manage_announcements.ManageAnnouncementsState
import com.mohamed.devz.feature.admin.presentation.manage_answers.ManageAnswersContent
import com.mohamed.devz.feature.admin.presentation.manage_answers.ManageAnswersState
import com.mohamed.devz.feature.admin.presentation.manage_companies.CompanyUiModel
import com.mohamed.devz.feature.admin.presentation.manage_companies.ManageCompaniesContent
import com.mohamed.devz.feature.admin.presentation.manage_companies.ManageCompaniesState
import com.mohamed.devz.feature.admin.presentation.manage_jobs.ManageJobsContent
import com.mohamed.devz.feature.admin.presentation.manage_jobs.ManageJobsState
import com.mohamed.devz.feature.admin.presentation.manage_questions.ManageQuestionsContent
import com.mohamed.devz.feature.admin.presentation.manage_questions.ManageQuestionsState
import com.mohamed.devz.feature.admin.presentation.manage_reports.ManageReportsContent
import com.mohamed.devz.feature.admin.presentation.manage_reports.ManageReportsState
import com.mohamed.devz.feature.admin.presentation.manage_reports.ReportUiModel
import com.mohamed.devz.feature.admin.presentation.manage_users.ManageUsersContent
import com.mohamed.devz.feature.admin.presentation.manage_users.ManageUsersState
import com.mohamed.devz.feature.authentication.presentation.BannedScreen
import com.mohamed.devz.feature.authentication.presentation.components.login_screen.presentation.LoginContent
import com.mohamed.devz.feature.authentication.presentation.components.login_screen.presentation.LoginState
import com.mohamed.devz.feature.authentication.presentation.components.signup_screen.presentation.SignUpContent
import com.mohamed.devz.feature.authentication.presentation.components.signup_screen.presentation.SignUpState
import com.mohamed.devz.feature.company.presentation.PendingApprovalScreen
import com.mohamed.devz.feature.company.presentation.company_dashboard.CompanyDashboardContent
import com.mohamed.devz.feature.company.presentation.company_dashboard.CompanyDashboardState
import com.mohamed.devz.feature.company.presentation.company_dashboard.CompanyJobUiModel
import com.mohamed.devz.feature.company.presentation.company_job_detail.CompanyJobDetailContent
import com.mohamed.devz.feature.company.presentation.company_job_detail.CompanyJobDetailState
import com.mohamed.devz.feature.company.presentation.company_job_detail.ProposalUiModel
import com.mohamed.devz.feature.company.presentation.company_profile.CompanyProfileContent
import com.mohamed.devz.feature.company.presentation.company_profile.CompanyProfileUiState
import com.mohamed.devz.feature.company.presentation.edit_company_profile.EditCompanyProfileContent
import com.mohamed.devz.feature.company.presentation.edit_company_profile.EditCompanyProfileState
import com.mohamed.devz.feature.core.domain.model.Account
import com.mohamed.devz.feature.core.domain.model.Answer
import com.mohamed.devz.feature.core.domain.model.JobPosting
import com.mohamed.devz.feature.core.domain.model.Notification
import com.mohamed.devz.feature.core.domain.model.Question
import com.mohamed.devz.feature.core.domain.model.Report
import com.mohamed.devz.feature.job.presentation.job_detail.JobDetailContent
import com.mohamed.devz.feature.job.presentation.job_detail.JobDetailState
import com.mohamed.devz.feature.job.presentation.job_detail.JobDetailUiModel
import com.mohamed.devz.feature.job.presentation.jobs_screen.JobListingUiModel
import com.mohamed.devz.feature.job.presentation.jobs_screen.JobsContent
import com.mohamed.devz.feature.job.presentation.jobs_screen.JobsState
import com.mohamed.devz.feature.job.presentation.post_job.PostJobContent
import com.mohamed.devz.feature.job.presentation.post_job.PostJobState
import com.mohamed.devz.feature.notification.presentation.NotificationType
import com.mohamed.devz.feature.notification.presentation.NotificationUiModel
import com.mohamed.devz.feature.notification.presentation.NotificationsContent
import com.mohamed.devz.feature.notification.presentation.NotificationsUiState
import com.mohamed.devz.feature.onboarding.presentation.OnboardingContent
import com.mohamed.devz.feature.profile.presentation.edit_profile.EditProfileContent
import com.mohamed.devz.feature.profile.presentation.edit_profile.EditProfileState
import com.mohamed.devz.feature.profile.presentation.view_profile.ProfileContent
import com.mohamed.devz.feature.profile.presentation.view_profile.ProfileState
import com.mohamed.devz.feature.profile.presentation.view_profile.util.ProfileQuestionUiModel
import com.mohamed.devz.feature.profile.presentation.view_profile.util.ProfileUiModel
import com.mohamed.devz.feature.question.presentation.add_edit_question.AddEditQuestionContent
import com.mohamed.devz.feature.question.presentation.add_edit_question.AddEditQuestionState
import com.mohamed.devz.feature.question.presentation.question_details.QuestionDetailContent
import com.mohamed.devz.feature.question.presentation.question_details.QuestionDetailUiModel
import com.mohamed.devz.feature.question.presentation.question_details.QuestionDetailsState
import com.mohamed.devz.feature.question.presentation.question_details.components.AnswerUiModel
import com.mohamed.devz.feature.question.presentation.util.SyntaxLanguage
import com.mohamed.devz.feature.question.presentation.view_questions.ViewQuestionsContent
import com.mohamed.devz.feature.question.presentation.view_questions.ViewQuestionsState
import com.mohamed.devz.feature.question.presentation.view_questions.util.QuestionFeedUiModel
import com.mohamed.devz.feature.settings.presentation.AppLanguage
import com.mohamed.devz.feature.settings.presentation.SettingsContent
import com.mohamed.devz.feature.splash.presentation.SplashContent
import com.mohamed.devz.navigation.components.home.HomeBottomBar
import com.mohamed.devz.ui.components.BrandBackground
import com.mohamed.devz.ui.components.brandCanvas
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.ThemeMode
import java.time.Duration
import java.time.Instant
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Renders every distinct full-screen state in both dark and light themes and
 * writes real PNGs to `docs/screenshots/<name>-content-{dark,light}.png`.
 *
 * One fresh composition per theme per test to guarantee the light frame is
 * actually recomposed (toggling theme mid-composition left both frames dark).
 *
 * Lists are filled with invented demo data so the pictures show a screen in use.
 *
 * `HomeScreen` is intentionally excluded: its content embeds Hilt-backed
 * screens (`ViewQuestionsScreen`, `NotificationsScreen`, `JobsScreen`,
 * `ProfileScreen`) which cannot be rendered in a plain Robolectric test.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(
    application = GalleryTestApp::class,
    sdk = [34],
    qualifiers = "w411dp-h891dp-420dpi",
)
class ScreenshotGalleryTest {

    @get:Rule
    val compose = createComposeRule()

    private fun capture(
        name: String,
        themeMode: ThemeMode,
        ui: @Composable () -> Unit,
        selectedTab: Int? = null,
        settleMillis: Long = 2_000,
        onboardingPage: Int = 0,
    ) {
        compose.mainClock.autoAdvance = false
        compose.setContent {
            DevzTheme(themeMode = themeMode) {
                if (selectedTab == null) {
                    ui()
                } else {
                    // Same layering as HomeContent: backdrop, tab content, floating bar.
                    Box(modifier = Modifier.fillMaxSize().brandCanvas()) {
                        ui()
                        HomeBottomBar(
                            selectedIndex = selectedTab,
                            unreadCount = 3,
                            onTabSelected = {},
                            onAddQuestion = {},
                            modifier = Modifier.align(Alignment.BottomCenter),
                        )
                    }
                }
            }
        }
        compose.mainClock.advanceTimeBy(settleMillis)
        repeat(onboardingPage) {
            compose.onNodeWithText("Next").performClick()
            compose.mainClock.advanceTimeBy(settleMillis)
        }
        compose.onRoot().captureRoboImage(
            "../docs/screenshots/$name-content-${themeMode.storageKey}.png",
        )
    }

    // ── Authentication ──────────────────────────────────────────────────────

    @Test fun loginDark() = capture("login", ThemeMode.DARK, loginUi)
    @Test fun loginLight() = capture("login", ThemeMode.LIGHT, loginUi)

    @Test fun signupDark() = capture("signup", ThemeMode.DARK, signupUi)
    @Test fun signupLight() = capture("signup", ThemeMode.LIGHT, signupUi)

    @Test fun bannedDark() = capture("banned", ThemeMode.DARK, bannedUi)
    @Test fun bannedLight() = capture("banned", ThemeMode.LIGHT, bannedUi)

    // ── Onboarding flow ──────────────────────────────────────────────────────

    @Test fun splashDark() = capture("splash", ThemeMode.DARK, splashUi, settleMillis = 1_350)
    @Test fun splashLight() = capture("splash", ThemeMode.LIGHT, splashUi, settleMillis = 1_350)

    @Test fun onboardingDark() = capture("onboarding", ThemeMode.DARK, onboardingUi)
    @Test fun onboardingLight() = capture("onboarding", ThemeMode.LIGHT, onboardingUi)

    @Test fun onboardingReviewDark() = capture("onboarding-review", ThemeMode.DARK, onboardingUi, onboardingPage = 1)
    @Test fun onboardingReviewLight() = capture("onboarding-review", ThemeMode.LIGHT, onboardingUi, onboardingPage = 1)

    @Test fun onboardingReputationDark() = capture("onboarding-reputation", ThemeMode.DARK, onboardingUi, onboardingPage = 2)
    @Test fun onboardingReputationLight() = capture("onboarding-reputation", ThemeMode.LIGHT, onboardingUi, onboardingPage = 2)

    // ── Feed ─────────────────────────────────────────────────────────────────

    @Test fun feedDark() = capture("feed", ThemeMode.DARK, feedUi, selectedTab = 0)
    @Test fun feedLight() = capture("feed", ThemeMode.LIGHT, feedUi, selectedTab = 0)

    // ── Question detail / editor ─────────────────────────────────────────────

    @Test fun questionDetailsDark() = capture("question-details", ThemeMode.DARK, questionDetailsUi)
    @Test fun questionDetailsLight() = capture("question-details", ThemeMode.LIGHT, questionDetailsUi)

    @Test fun addEditQuestionDark() = capture("add-edit-question", ThemeMode.DARK, addEditQuestionUi)
    @Test fun addEditQuestionLight() = capture("add-edit-question", ThemeMode.LIGHT, addEditQuestionUi)

    // ── Profile ──────────────────────────────────────────────────────────────

    @Test fun profileDark() = capture("profile", ThemeMode.DARK, profileUi, selectedTab = 4)
    @Test fun profileLight() = capture("profile", ThemeMode.LIGHT, profileUi, selectedTab = 4)

    @Test fun developerProfileDark() = capture("developer-profile", ThemeMode.DARK, developerProfileUi)
    @Test fun developerProfileLight() = capture("developer-profile", ThemeMode.LIGHT, developerProfileUi)

    @Test fun adminProfileDark() = capture("admin-profile", ThemeMode.DARK, adminProfileUi, selectedTab = 4)
    @Test fun adminProfileLight() = capture("admin-profile", ThemeMode.LIGHT, adminProfileUi, selectedTab = 4)

    @Test fun editProfileDark() = capture("edit-profile", ThemeMode.DARK, editProfileUi)
    @Test fun editProfileLight() = capture("edit-profile", ThemeMode.LIGHT, editProfileUi)

    @Test fun settingsDark() = capture("settings", ThemeMode.DARK, settingsUi(ThemeMode.DARK))
    @Test fun settingsLight() = capture("settings", ThemeMode.LIGHT, settingsUi(ThemeMode.LIGHT))

    // ── Notifications ────────────────────────────────────────────────────────

    @Test fun notificationsDark() = capture("notifications", ThemeMode.DARK, notificationsUi, selectedTab = 2)
    @Test fun notificationsLight() = capture("notifications", ThemeMode.LIGHT, notificationsUi, selectedTab = 2)

    // ── Jobs ─────────────────────────────────────────────────────────────────

    @Test fun jobsDark() = capture("jobs", ThemeMode.DARK, jobsUi, selectedTab = 3)
    @Test fun jobsLight() = capture("jobs", ThemeMode.LIGHT, jobsUi, selectedTab = 3)

    @Test fun jobDetailDark() = capture("job-detail", ThemeMode.DARK, jobDetailUi)
    @Test fun jobDetailLight() = capture("job-detail", ThemeMode.LIGHT, jobDetailUi)

    @Test fun postJobDark() = capture("post-job", ThemeMode.DARK, postJobUi)
    @Test fun postJobLight() = capture("post-job", ThemeMode.LIGHT, postJobUi)

    @Test fun pendingApprovalDark() = capture("pending-approval", ThemeMode.DARK, pendingApprovalUi)
    @Test fun pendingApprovalLight() = capture("pending-approval", ThemeMode.LIGHT, pendingApprovalUi)

    // ── Company ──────────────────────────────────────────────────────────────

    @Test fun companyDashboardDark() = capture("company-dashboard", ThemeMode.DARK, companyDashboardUi)
    @Test fun companyDashboardLight() = capture("company-dashboard", ThemeMode.LIGHT, companyDashboardUi)

    @Test fun companyProfileDark() = capture("company-profile", ThemeMode.DARK, companyProfileUi)
    @Test fun companyProfileLight() = capture("company-profile", ThemeMode.LIGHT, companyProfileUi)

    @Test fun companyJobDetailDark() = capture("company-job-detail", ThemeMode.DARK, companyJobDetailUi)
    @Test fun companyJobDetailLight() = capture("company-job-detail", ThemeMode.LIGHT, companyJobDetailUi)

    @Test fun editCompanyProfileDark() = capture("edit-company-profile", ThemeMode.DARK, editCompanyProfileUi)
    @Test fun editCompanyProfileLight() = capture("edit-company-profile", ThemeMode.LIGHT, editCompanyProfileUi)

    // ── Admin ────────────────────────────────────────────────────────────────

    @Test fun adminDashboardDark() = capture("admin-dashboard", ThemeMode.DARK, adminDashboardUi)
    @Test fun adminDashboardLight() = capture("admin-dashboard", ThemeMode.LIGHT, adminDashboardUi)

    @Test fun manageUsersDark() = capture("manage-users", ThemeMode.DARK, manageUsersUi)
    @Test fun manageUsersLight() = capture("manage-users", ThemeMode.LIGHT, manageUsersUi)

    @Test fun manageQuestionsDark() = capture("manage-questions", ThemeMode.DARK, manageQuestionsUi)
    @Test fun manageQuestionsLight() = capture("manage-questions", ThemeMode.LIGHT, manageQuestionsUi)

    @Test fun manageAnswersDark() = capture("manage-answers", ThemeMode.DARK, manageAnswersUi)
    @Test fun manageAnswersLight() = capture("manage-answers", ThemeMode.LIGHT, manageAnswersUi)

    @Test fun manageAnnouncementsDark() = capture("manage-announcements", ThemeMode.DARK, manageAnnouncementsUi)
    @Test fun manageAnnouncementsLight() = capture("manage-announcements", ThemeMode.LIGHT, manageAnnouncementsUi)

    @Test fun manageJobsDark() = capture("manage-jobs", ThemeMode.DARK, manageJobsUi)
    @Test fun manageJobsLight() = capture("manage-jobs", ThemeMode.LIGHT, manageJobsUi)

    @Test fun manageCompaniesDark() = capture("manage-companies", ThemeMode.DARK, manageCompaniesUi)
    @Test fun manageCompaniesLight() = capture("manage-companies", ThemeMode.LIGHT, manageCompaniesUi)

    @Test fun manageReportsDark() = capture("manage-reports", ThemeMode.DARK, manageReportsUi)
    @Test fun manageReportsLight() = capture("manage-reports", ThemeMode.LIGHT, manageReportsUi)
}

// ── Screen content (mirrors the private fixtures in each screen's @Preview) ──

private val loginUi: @Composable () -> Unit = {
    BrandBackground {
        LoginContent(
            state = LoginState(),
            onNavigateToRegister = {},
            onUsernameChanged = {},
            onPasswordChanged = {},
            onLoginClicked = {},
        )
    }
}

private val signupUi: @Composable () -> Unit = {
    BrandBackground(accentCenter = Offset(0.65f, 0.58f)) {
        SignUpContent(
            state = SignUpState(),
            onNavigateToLogin = {},
            onCompanyNameChanged = {},
            onFullNameChanged = {},
            onUsernameChanged = {},
            onEmailChanged = {},
            onPasswordChanged = {},
            onConfirmPasswordChanged = {},
            onIsCompanyToggled = {},
            onRegisterClicked = {},
        )
    }
}

private val bannedUi: @Composable () -> Unit = { BannedScreen() }

private val splashUi: @Composable () -> Unit = { SplashContent(onAnimationFinished = {}) }

private val onboardingUi: @Composable () -> Unit = { OnboardingContent(onFinish = {}) }

private val feedUi: @Composable () -> Unit = {
    ViewQuestionsContent(
        state = ViewQuestionsState(
            questions = listOf(previewQuestion, previewQuestion2),
            pinnedQuestions = listOf(previewQuestionPinned),
            isLoading = false,
            currentAccountId = 2,
        ),
        pagerState = rememberPagerState(pageCount = { 2 }),
        coroutineScope = rememberCoroutineScope(),
        onSearchQueryChanged = {},
        onTabSelected = {},
        onLoadNextPage = {},
        onRefresh = {},
        onQuestionClick = {},
        onAuthorClick = {},
        onShowReport = {},
        onDismissReport = {},
    )
}

private val questionDetailsUi: @Composable () -> Unit = {
    QuestionDetailContent(
        state = QuestionDetailsState(
            question = previewQuestionDetail,
            answers = listOf(previewAnswerUi, previewAnswerUi2),
            isLoading = false,
            currentAccountId = 5,
        ),
        questionId = 1,
        navigateUp = {},
        snackbarHostState = SnackbarHostState(),
        onNavigateToProfile = {},
        onEditQuestion = {},
        onRetryLoad = {},
        onLikeClick = {},
        onAnswerVoteClick = {},
        onAcceptAnswer = {},
        onCodeLongPress = {},
        onShowReport = {},
        onDismissReport = {},
        onPinClick = {},
        onAnswerTextChange = {},
        onPostAnswer = {},
        onCodeEditorClick = {},
        onCodeChange = {},
        onCodeDone = {},
        onCodeClear = {},
    )
}

private val addEditQuestionUi: @Composable () -> Unit = {
    AddEditQuestionContent(
        state = AddEditQuestionState(
            title = "How to handle deep links in Compose Navigation?",
            body = "I'm trying to navigate to a specific screen using a deep link but it keeps opening the Home screen.",
            code = "composable<Route.Details>(\n    deepLinks = listOf(navDeepLink<Route.Details>(uri)),\n) { DetailsScreen(it.toRoute()) }",
            tags = listOf("compose", "navigation"),
        ),
        isEdit = false,
        navigateUp = {},
        onTitleChanged = {},
        onBodyChanged = {},
        onLanguageSelected = {},
        onCodeChanged = {},
        onTagInputChanged = {},
        onAddTag = {},
        onRemoveTag = {},
        onShowTagInput = {},
        onPublish = {},
    )
}

private val profileUi: @Composable () -> Unit = {
    ProfileContent(
        state = sampleProfileState,
        showImagePreview = false,
        onImagePreviewChange = {},
        onRefresh = {},
        onEditProfile = {},
        onQuestionClick = {},
        onToggleFollow = {},
        onShowFollowers = {},
        onShowFollowing = {},
        onDismissDialog = {},
        onShowReport = {},
        onDismissReport = {},
        onFullScreenChanged = {},
        navigateUp = {},
    )
}

private val developerProfileUi: @Composable () -> Unit = {
    ProfileContent(
        state = developerProfileState,
        modifier = Modifier.brandCanvas(),
        showImagePreview = false,
        onImagePreviewChange = {},
        onRefresh = {},
        onEditProfile = {},
        onQuestionClick = {},
        onToggleFollow = {},
        onShowFollowers = {},
        onShowFollowing = {},
        onDismissDialog = {},
        onShowReport = {},
        onDismissReport = {},
        navigateUp = {},
    )
}

private val adminProfileUi: @Composable () -> Unit = {
    ProfileContent(
        state = adminProfileState,
        showImagePreview = false,
        onImagePreviewChange = {},
        onRefresh = {},
        onEditProfile = {},
        onQuestionClick = {},
        onToggleFollow = {},
        onShowFollowers = {},
        onShowFollowing = {},
        onDismissDialog = {},
        onShowReport = {},
        onDismissReport = {},
        onFullScreenChanged = {},
        onAdminPanelClick = {},
        navigateUp = {},
    )
}

private val editProfileUi: @Composable () -> Unit = {
    EditProfileContent(
        state = EditProfileState(
            fullName = "John Doe",
            username = "johndoe",
            bio = "Android developer passionate about Compose.",
            skills = listOf("Kotlin", "Compose", "KMP"),
            github = "https://github.com/johndoe",
            linkedin = "https://linkedin.com/in/johndoe",
            website = "https://johndoe.dev",
        ),
        onNavigateUp = {},
        onSave = {},
        onPickImage = {},
        onClearError = {},
        onFullNameChanged = {},
        onUsernameChanged = {},
        onBioChanged = {},
        onAddSkill = {},
        onRemoveSkill = {},
        onShowSkillInput = {},
        onSkillInputChanged = {},
        onGithubChanged = {},
        onLinkedinChanged = {},
        onWebsiteChanged = {},
    )
}

private fun settingsUi(themeMode: ThemeMode): @Composable () -> Unit = {
    SettingsContent(
        themeMode = themeMode,
        language = AppLanguage.SYSTEM,
        onNavigateUp = {},
        onSelectThemeMode = {},
        onSelectLanguage = {},
        onLogoutConfirm = {},
    )
}

private val notificationsUi: @Composable () -> Unit = {
    NotificationsContent(
        state = NotificationsUiState(
            notifications = listOf(
                NotificationUiModel(
                    id = "1",
                    type = NotificationType.ANSWER,
                    message = "answered your question",
                    actorName = "Sara",
                    questionId = 10,
                    questionTitle = "How does Flutter handle hot reload?",
                    timeAgo = "2h ago",
                    isRead = false,
                    senderType = "user",
                ),
                NotificationUiModel(
                    id = "4",
                    type = NotificationType.ACCEPTED,
                    message = "accepted your answer",
                    actorName = "Lina",
                    questionId = 12,
                    questionTitle = "StateFlow or SharedFlow for one-time events?",
                    timeAgo = "3h ago",
                    isRead = false,
                    senderType = "user",
                ),
                NotificationUiModel(
                    id = "5",
                    type = NotificationType.FOLLOWER,
                    message = "started following you",
                    actorName = "Omar",
                    questionId = 0,
                    questionTitle = "",
                    timeAgo = "5h ago",
                    isRead = false,
                    senderType = "user",
                ),
                NotificationUiModel(
                    id = "2",
                    type = NotificationType.UPVOTE,
                    message = "upvoted your answer",
                    actorName = "Omar",
                    questionId = 11,
                    questionTitle = "Best practices for Jetpack Compose",
                    timeAgo = "1d ago",
                    isRead = true,
                    senderType = "user",
                ),
                NotificationUiModel(
                    id = "6",
                    type = NotificationType.LIKE,
                    message = "liked your question",
                    actorName = "Hadi",
                    questionId = 13,
                    questionTitle = "Why does my list jump to the top?",
                    timeAgo = "2d ago",
                    isRead = true,
                    senderType = "user",
                ),
                NotificationUiModel(
                    id = "3",
                    type = NotificationType.SYSTEM,
                    message = "devZ maintenance\nScheduled maintenance on Sunday at 02:00 AM.",
                    actorName = null,
                    questionId = 0,
                    questionTitle = "",
                    timeAgo = "3d ago",
                    isRead = true,
                    senderType = "system",
                ),
            ),
        ),
    )
}

private val jobsUi: @Composable () -> Unit = {
    JobsContent(
        state = JobsState(jobs = previewListings, filteredJobs = previewListings),
        onJobClick = {},
        onCompanyClick = {},
        onFilterSelected = {},
        onRefresh = {},
    )
}

private val jobDetailUi: @Composable () -> Unit = {
    JobDetailContent(
        state = JobDetailState(
            job = JobDetailUiModel(
                id = 1,
                accountId = 1,
                companyName = "Acme Labs",
                title = "Senior Android Developer",
                description = "Join a small team building developer tools used every day. You will own features from design to release, review code with care and mentor two junior developers.\n\nWhat we look for:\n• Kotlin and Jetpack Compose in production\n• Clean architecture and tests\n• Clear written communication",
                salaryRange = "$80k - $120k",
                jobType = "full-time",
                createdAt = "2026-12-28T08:30:00Z",
                status = "approved",
                applicantCount = 3,
            ),
            currentAccountId = 2,
        ),
        onNavigateUp = {},
        onProfileClick = {},
        onRetry = {},
        onShowReport = {},
        onApply = {},
    )
}

private val postJobUi: @Composable () -> Unit = {
    PostJobContent(
        state = PostJobState(
            title = "Senior Android Developer",
            description = "We are looking for a senior Android developer.",
            salaryRange = "$80k - $120k",
            jobType = "full-time",
            canSubmit = true,
        ),
        onNavigateUp = {},
        onTitleChanged = {},
        onDescriptionChanged = {},
        onSalaryRangeChanged = {},
        onJobTypeSelected = {},
        onFieldFocusChanged = { _, _ -> },
        onSubmit = {},
    )
}

private val pendingApprovalUi: @Composable () -> Unit = { PendingApprovalScreen(onGoToHome = {}) }

private val companyDashboardUi: @Composable () -> Unit = {
    CompanyDashboardContent(
        state = previewDashboardState,
        onRefresh = {},
        onPostJob = {},
        onJobClick = {},
        onLogout = {},
    )
}

private val companyProfileUi: @Composable () -> Unit = {
    CompanyProfileContent(
        state = CompanyProfileUiState(
            companyName = "Acme Labs",
            description = "Building awesome developer tools since 2021.",
            location = "Amman, Jordan",
            industry = "Software",
            website = "https://acme.dev",
            isVerified = true,
            isOwnProfile = true,
            postedJobs = previewCompanyJobs,
            totalJobs = 4,
            totalApplicants = 37,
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

private val companyJobDetailUi: @Composable () -> Unit = {
    CompanyJobDetailContent(
        state = CompanyJobDetailState(
            job = JobPosting(
                id = 1,
                companyName = "Acme Labs",
                title = "Senior Android Developer",
                description = "Join a small team building developer tools used every day.",
                salaryRange = "$80k - $120k",
                jobType = "full-time",
            ),
            proposals = previewProposals,
            isLoading = false,
        ),
        onNavigateUp = {},
        onProfileClick = {},
        onRetry = {},
        onApprove = { _, _ -> },
    )
}

private val editCompanyProfileUi: @Composable () -> Unit = {
    EditCompanyProfileContent(
        state = EditCompanyProfileState(
            companyName = "Acme Labs",
            industry = "Software",
            location = "Amman, Jordan",
            website = "https://acme.dev",
            twitterUrl = "https://twitter.com/acme",
            description = "We build developer tools.",
            bio = "Hiring great engineers.",
            isLoading = false,
        ),
        onDismiss = {},
        onPickImage = {},
        onSave = {},
        onCompanyNameChanged = {},
        onIndustryChanged = {},
        onLocationChanged = {},
        onWebsiteChanged = {},
        onTwitterChanged = {},
        onDescriptionChanged = {},
        onBioChanged = {},
    )
}

private val adminDashboardUi: @Composable () -> Unit = {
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

private val manageUsersUi: @Composable () -> Unit = {
    ManageUsersContent(
        state = ManageUsersState(
            filteredAccounts = previewAccounts,
            selectedFilter = 0,
            isLoading = false,
        ),
        onNavigateUp = {},
        onUserClick = {},
        onSearchQueryChanged = {},
        onRefresh = {},
        onFilterAll = {},
        onFilterBanned = {},
        onFilterPro = {},
        onFilterAdmin = {},
        onBanUser = {},
        onUnbanUser = {},
        onConfirmBan = {},
        onDismissBanDialog = {},
        onShowProDialog = {},
        onConfirmPro = {},
        onDismissProDialog = {},
        onShowAdminDialog = {},
        onConfirmAdmin = {},
        onDismissAdminDialog = {},
    )
}

private val manageQuestionsUi: @Composable () -> Unit = {
    ManageQuestionsContent(
        state = ManageQuestionsState(
            filteredQuestions = previewQuestionsDomain,
            authorNames = previewNames,
            isLoading = false,
        ),
        onNavigateUp = {},
        onQuestionClick = {},
        onSearchQueryChanged = {},
        onFilterAll = {},
        onFilterHidden = {},
        onRefresh = {},
        onHideQuestion = {},
        onUnhideQuestion = {},
        onConfirmHide = {},
        onDismissHideDialog = {},
    )
}

private val manageAnswersUi: @Composable () -> Unit = {
    ManageAnswersContent(
        state = ManageAnswersState(
            filteredAnswers = previewAnswersDomain,
            authorNames = previewNames,
            questionTitles = previewTitles,
            isLoading = false,
        ),
        onNavigateUp = {},
        onAnswerClick = {},
        onSearchQueryChanged = {},
        onRefresh = {},
        onDeleteAnswer = {},
        onConfirmDelete = {},
        onDismissDeleteDialog = {},
    )
}

private val manageAnnouncementsUi: @Composable () -> Unit = {
    ManageAnnouncementsContent(
        state = ManageAnnouncementsState(
            announcements = previewAnnouncements,
            isLoading = false,
        ),
        onNavigateUp = {},
        onTitleChanged = {},
        onMessageChanged = {},
        onCreateAnnouncement = {},
        onShowCreateDialog = {},
        onDismissCreateDialog = {},
        onDeleteAnnouncement = {},
        onConfirmDelete = {},
        onDismissDeleteDialog = {},
        onRefresh = {},
        snackbarHostState = SnackbarHostState(),
    )
}

private val manageJobsUi: @Composable () -> Unit = {
    ManageJobsContent(
        state = ManageJobsState(
            jobs = previewPendingJobs,
            companyLogos = emptyMap(),
            isLoading = false,
        ),
        onNavigateUp = {},
        onCompanyClick = {},
        onJobClick = {},
        onApproveJob = {},
        onRejectJob = {},
        onConfirmApprove = {},
        onDismissDialog = {},
        onRefresh = {},
        snackbarHostState = SnackbarHostState(),
    )
}

private val manageCompaniesUi: @Composable () -> Unit = {
    ManageCompaniesContent(
        state = ManageCompaniesState(
            companies = previewCompanies,
            filteredCompanies = previewCompanies,
            isLoading = false,
        ),
        onNavigateUp = {},
        onCompanyClick = {},
        onSearchQueryChanged = {},
        onToggleSubscription = { _, _ -> },
        onRefresh = {},
        snackbarHostState = SnackbarHostState(),
    )
}

private val manageReportsUi: @Composable () -> Unit = {
    ManageReportsContent(
        state = ManageReportsState(
            allReports = previewReports,
            filteredReports = previewReports,
            isLoading = false,
        ),
        onNavigateUp = {},
        onFilterSelected = {},
        onRefresh = {},
        onSelectReport = {},
        onDismissDetail = {},
        onDismissReport = {},
        onDeleteContent = {},
        onBanUser = {},
        snackbarHostState = SnackbarHostState(),
    )
}

// ── Fixtures (mirrors the private fixtures in each screen's @Preview) ────────

private val previewQuestion = QuestionFeedUiModel(
    id = 1,
    authorAccountId = 10,
    authorName = "Ahmed Ali",
    authorAvatarUrl = "",
    timeAgo = "2h",
    category = "Kotlin",
    title = "How to handle deep links in Compose Navigation?",
    preview = "I'm trying to navigate to a specific screen using a deep link but it keeps opening the Home screen.",
    codeSnippet = "composable<Route.Details>(\n    deepLinks = listOf(navDeepLink<Route.Details>(uri)),\n) { entry -> DetailsScreen(entry.toRoute()) }",
    tags = listOf("compose", "navigation"),
    likes = 12,
    answers = 3,
    isAuthorPro = true,
)

private val previewQuestion2 = QuestionFeedUiModel(
    id = 2,
    authorAccountId = 11,
    authorName = "Sara Khaled",
    authorAvatarUrl = "",
    timeAgo = "5h",
    category = "Kotlin",
    title = "What is the difference between apply and also?",
    preview = "Both are scope functions but I can't tell when to use which.",
    codeSnippet = "val l = list.map {\n    it * 2\n}.also { println(it) }",
    tags = listOf("kotlin", "scope-functions"),
    likes = 8,
    answers = 5,
)

private val previewQuestionPinned = QuestionFeedUiModel(
    id = 3,
    authorAccountId = 10,
    authorName = "Ahmed Ali",
    authorAvatarUrl = "",
    timeAgo = "1d",
    category = "Compose",
    title = "Pinned: Best practices for state hoisting",
    preview = "A pinned question to show off the pinned feed section.",
    codeSnippet = null,
    tags = listOf("compose"),
    likes = 50,
    answers = 20,
    isPinned = true,
)

private val previewQuestionDetail = QuestionDetailUiModel(
    title = "How to handle deep links in Compose Navigation?",
    authorName = "Ahmed Ali",
    authorAvatarUrl = "",
    authorAccountId = 10,
    timeAgo = "2h ago",
    tags = listOf("compose", "navigation"),
    body = "I'm trying to navigate to a specific screen using a deep link but it keeps opening the Home screen.",
    language = SyntaxLanguage.KOTLIN,
    code = "composable<Route.QuestionDetails>(\n    deepLinks = listOf(navDeepLink { uriPattern = \"devz://question/{id}\" })\n)",
    likes = 12,
    answersCount = 3,
    isAuthorPro = true,
)

private val previewAnswerUi = AnswerUiModel(
    answerId = 1,
    authorName = "Sara Khaled",
    avatarUrl = "",
    authorAccountId = 11,
    body = "Make sure your deep link URI matches the pattern exactly, including the scheme.",
    isAccepted = true,
    likes = 5,
    timeAgo = "1h ago",
    code = "android:host=\"question\"",
    language = SyntaxLanguage.KOTLIN,
)

private val previewAnswerUi2 = previewAnswerUi.copy(
    answerId = 2,
    authorName = "Omar Nasser",
    authorAccountId = 12,
    body = "Also check that the activity is exported in the manifest.",
    isAccepted = false,
    likes = 2,
    timeAgo = "40m ago",
    code = null,
)

private val sampleProfile = ProfileUiModel(
    fullName = "Ahmad Khatib",
    username = "akhatib_dev",
    imageUrl = "",
    bio = "Android developer building with Kotlin & Compose. Open source enthusiast.",
    points = "1280",
    answerCount = 42,
    questionCount = 17,
    acceptedRate = "72%",
    skills = listOf("Kotlin", "Jetpack Compose", "Supabase"),
    githubUrl = "github.com/akhatib",
    linkedInUrl = "",
    websiteUrl = "akhatib.dev",
    isPro = true,
)

private val sampleProfileState = ProfileState(
    id = 1,
    profile = sampleProfile,
    myQuestions = listOf(
        ProfileQuestionUiModel(1, "How to handle deep links in Compose Navigation?", "2h ago", 12, 3, listOf("compose", "navigation")),
        ProfileQuestionUiModel(2, "Why does my list jump to the top?", "3d ago", 21, 6, listOf("compose", "lazylist")),
    ),
    isOwnProfile = true,
    followersCount = 128,
    followingCount = 64,
)

private val developerProfileState = sampleProfileState.copy(
    id = 11,
    profile = sampleProfile.copy(
        fullName = "Sara Khaled",
        username = "sara_dev",
        bio = "Kotlin backend and Android. I answer questions about coroutines.",
        points = "640",
        answerCount = 58,
        questionCount = 9,
        acceptedRate = "81%",
        isPro = false,
    ),
    myQuestions = listOf(
        ProfileQuestionUiModel(3, "What is the difference between apply and also?", "5h ago", 8, 5, listOf("kotlin", "scope-functions")),
        ProfileQuestionUiModel(4, "Testing a flow that never completes", "6d ago", 17, 4, listOf("coroutines", "testing")),
    ),
    isOwnProfile = false,
    followersCount = 212,
    followingCount = 40,
)

private val adminProfile = sampleProfile.copy(isAdmin = true)

private val adminProfileState = sampleProfileState.copy(profile = adminProfile)

private val previewCompanyJobs = listOf(
    CompanyJobUiModel(1, "Senior Android Developer", "approved", "2026-12-28T08:30:00Z"),
    CompanyJobUiModel(3, "Compose UI Engineer", "approved", "2026-12-24T10:00:00Z"),
    CompanyJobUiModel(4, "Kotlin Multiplatform Developer", "pending", "2026-12-22T07:15:00Z"),
    CompanyJobUiModel(5, "Junior Android Developer", "approved", "2026-12-18T12:45:00Z"),
)

private val previewDashboardState = CompanyDashboardState(
    companyName = "Acme Labs",
    logoUrl = "",
    website = "https://acme.dev",
    description = "We build developer tools.",
    subscriptionStatus = "active",
    offeredJobs = previewCompanyJobs,
    reservedJobs = listOf(
        CompanyJobUiModel(
            id = 2,
            title = "Backend Engineer",
            status = "pending",
            createdAt = "2026-12-26T09:00:00Z",
        )
    ),
    selectedTab = 0,
    isLoading = false,
)

private val previewProposal = ProposalUiModel(
    applicationId = 1,
    applicantId = 2,
    fullName = "Sara Ali",
    username = "sara",
    avatarUrl = "",
    email = "sara@example.com",
    whatsapp = "+12345678",
    points = 120,
    status = "pending",
    coverLetter = "I am very interested in this role and have five years of Android experience.",
    createdAt = "2026-12-28T08:30:00Z",
    isPro = true,
)

private val previewAccount = Account(
    id = 1,
    username = "ahmed",
    fullName = "Ahmed Ali",
    email = "ahmed@devz.app",
    password = "",
    imageUrl = "",
    bio = "Android developer",
    techStack = "Kotlin, Compose",
    githubUrl = "",
    linkedInUrl = "",
    websiteUrl = "",
    points = 120,
)

private val previewQuestionDomain = Question(
    id = 1,
    title = "How to handle deep links in Compose Navigation?",
    description = "I'm trying to navigate to a specific screen using a deep link.",
    code = "",
    likesCount = 12,
    answersCount = 3,
    tags = "compose,navigation",
    langTypeId = 1,
    accountId = 1,
    createdAt = "2026-12-28T08:30:00Z",
)

private val previewAnswerDomain = Answer(
    id = 1,
    description = "Make sure your deep link URI matches the pattern exactly, including the scheme.",
    accepted = true,
    votedIds = "",
    questionId = 1,
    accountId = 2,
    createdAt = "2026-12-28T08:30:00Z",
    code = null,
)

private val previewNotification = Notification(
    id = 1,
    typeId = 6,
    userId = 0,
    actorId = 0,
    questionId = 0,
    answerId = null,
    type = "system",
    message = "devZ maintenance\nScheduled maintenance on Sunday at 02:00 AM.",
    isRead = false,
    createdAt = "2026-12-28T08:30:00Z",
    senderType = "system",
    isGlobal = true,
)

private val previewJob = JobPosting(
    id = 1,
    companyName = "Acme Labs",
    title = "Senior Android Developer",
    description = "Join a small team building developer tools used every day.",
    salaryRange = "$80k - $120k",
    jobType = "full-time",
    status = "pending",
    createdAt = "2026-12-28T08:30:00Z",
    accountId = 1,
)

private val previewCompany = CompanyUiModel(
    id = 1,
    companyName = "Acme Labs",
    logoUrl = "",
    website = "https://acme.dev",
    subscriptionStatus = "pending",
    accountId = 1,
)

private val previewReport = ReportUiModel(
    report = Report(
        id = 1,
        reporterId = 1,
        reportedType = "question",
        reportedId = 1,
        reason = "Spam",
        details = "This content looks like spam.",
        status = "pending",
        createdAt = "2026-12-28T08:30:00Z",
    ),
    reporterName = "Ahmed Ali",
    reporterAvatar = "",
    targetTitle = "How to handle deep links in Compose Navigation?",
    ownerAccountId = 2,
)

// ── Demo lists ──────────────────────────────────────────────────────────────

private fun hoursAgo(hours: Long): String = Instant.now().minus(Duration.ofHours(hours)).toString()

private val previewListings = listOf(
    JobListingUiModel(1, 1, "Acme Labs", "", "Senior Android Developer", "$80k - $120k", "full-time", hoursAgo(3)),
    JobListingUiModel(2, 2, "Northwind Studio", "", "Compose UI Engineer", "$60k - $85k", "remote", hoursAgo(9)),
    JobListingUiModel(3, 3, "Olive Systems", "", "Kotlin Backend Developer", "$55k - $75k", "remote", hoursAgo(30)),
    JobListingUiModel(4, 4, "Bright Pixel", "", "Mobile QA Engineer", "$25 - $35 / hour", "part-time", hoursAgo(52)),
    JobListingUiModel(5, 5, "Harbor Tech", "", "Junior Android Developer", "$30k - $40k", "full-time", hoursAgo(75)),
)

private val previewProposals = listOf(
    previewProposal,
    previewProposal.copy(
        applicationId = 2,
        applicantId = 3,
        fullName = "Omar Nasser",
        username = "omar",
        email = "omar@example.com",
        points = 640,
        coverLetter = "I built and shipped two Compose apps, and I enjoy writing tests as much as features.",
        isPro = false,
    ),
    previewProposal.copy(
        applicationId = 3,
        applicantId = 4,
        fullName = "Lina Haddad",
        username = "lina",
        email = "lina@example.com",
        points = 310,
        coverLetter = "Android developer for four years, focused on performance and accessibility.",
        isPro = false,
    ),
)

private val previewAccounts = listOf(
    previewAccount.copy(isPro = true, points = 1280),
    previewAccount.copy(id = 2, username = "sara_dev", fullName = "Sara Khaled", points = 640),
    previewAccount.copy(id = 3, username = "omar_n", fullName = "Omar Nasser", points = 410, isAdmin = true),
    previewAccount.copy(id = 4, username = "lina_h", fullName = "Lina Haddad", points = 310, isPro = true),
    previewAccount.copy(id = 5, username = "hadi", fullName = "Hadi Saleh", points = 45, isBanned = true),
)

private val previewNames = mapOf(1 to "Ahmed Ali", 2 to "Sara Khaled", 3 to "Omar Nasser", 4 to "Lina Haddad")

private val previewTitles = mapOf(
    1 to "How to handle deep links in Compose Navigation?",
    2 to "StateFlow or SharedFlow for one-time events?",
    3 to "Why does my list jump to the top?",
)

private val previewQuestionsDomain = listOf(
    previewQuestionDomain,
    previewQuestionDomain.copy(id = 2, title = previewTitles.getValue(2), tags = "coroutines,flow", likesCount = 34, answersCount = 7, accountId = 4),
    previewQuestionDomain.copy(id = 3, title = previewTitles.getValue(3), tags = "compose,lazylist", likesCount = 21, answersCount = 6, accountId = 2),
    previewQuestionDomain.copy(id = 4, title = "Get rich quick, click here", tags = "offtopic", likesCount = 0, answersCount = 0, accountId = 3, isHidden = true),
)

private val previewAnswersDomain = listOf(
    previewAnswerDomain.copy(votedIds = "1,3,4,5,6"),
    previewAnswerDomain.copy(id = 2, description = "Use a Channel exposed as a flow, so each event is handled once.", questionId = 2, accountId = 3, votedIds = "1,2,4"),
    previewAnswerDomain.copy(id = 3, description = "Give every item a stable key and it keeps its place.", questionId = 3, accountId = 4, votedIds = "1,2"),
    previewAnswerDomain.copy(id = 4, description = "Works for me after a clean build.", accepted = false, questionId = 3, accountId = 1),
)

private val previewAnnouncements = listOf(
    previewNotification,
    previewNotification.copy(id = 2, message = "Code in the feed\nQuestions now show highlighted code right in the list.", createdAt = "2026-12-20T09:00:00Z"),
    previewNotification.copy(id = 3, message = "Jobs are open\nCompanies can post roles. Every post is reviewed first.", createdAt = "2026-12-11T14:20:00Z"),
    previewNotification.copy(id = 4, message = "Welcome to devZ\nAsk clearly, answer kindly.", createdAt = "2026-12-01T07:00:00Z"),
)

private val previewPendingJobs = listOf(
    previewJob,
    previewJob.copy(id = 2, companyName = "Northwind Studio", title = "Compose UI Engineer", salaryRange = "$60k - $85k", jobType = "remote"),
    previewJob.copy(id = 3, companyName = "Olive Systems", title = "Kotlin Backend Developer", salaryRange = "$55k - $75k", jobType = "remote"),
    previewJob.copy(id = 4, companyName = "Bright Pixel", title = "Mobile QA Engineer", salaryRange = "$25 - $35 / hour", jobType = "part-time"),
)

private val previewCompanies = listOf(
    previewCompany,
    previewCompany.copy(id = 2, companyName = "Northwind Studio", website = "https://northwind.example", subscriptionStatus = "active", accountId = 2),
    previewCompany.copy(id = 3, companyName = "Olive Systems", website = "https://olive.example", subscriptionStatus = "active", accountId = 3),
    previewCompany.copy(id = 4, companyName = "Bright Pixel", website = "https://brightpixel.example", accountId = 4),
    previewCompany.copy(id = 5, companyName = "Harbor Tech", website = "https://harbor.example", subscriptionStatus = "active", accountId = 5),
)

private val previewReports = listOf(
    previewReport,
    previewReport.copy(
        report = previewReport.report.copy(id = 2, reportedType = "answer", reason = "Harassment", details = "Rude reply to a beginner."),
        reporterName = "Lina Haddad",
        targetTitle = "Works for me, learn to read the docs.",
    ),
    previewReport.copy(
        report = previewReport.report.copy(id = 3, reportedType = "job", reason = "Inappropriate", details = "Asks for a payment to apply.", status = "reviewed"),
        reporterName = "Omar Nasser",
        targetTitle = "Data entry from home",
    ),
    previewReport.copy(
        report = previewReport.report.copy(id = 4, reportedType = "user", reason = "Other", details = "Copied my profile.", status = "dismissed"),
        reporterName = "Sara Khaled",
        targetTitle = "sara_dev2",
    ),
)

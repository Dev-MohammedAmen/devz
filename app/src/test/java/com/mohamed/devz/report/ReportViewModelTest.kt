package com.mohamed.devz.report

import com.mohamed.devz.feature.core.data.data_source.local.FcmPushSender
import com.mohamed.devz.feature.core.domain.repository.AccountRepository
import com.mohamed.devz.feature.core.domain.repository.NotificationRepository
import com.mohamed.devz.feature.core.domain.repository.NotificationTypeRepository
import com.mohamed.devz.feature.core.domain.repository.ReportRepository
import com.mohamed.devz.feature.core.domain.repository.UserPreferencesRepository
import com.mohamed.devz.feature.core.domain.util.Error
import com.mohamed.devz.feature.core.domain.util.Result
import com.mohamed.devz.feature.core.presentation.util.UiText
import com.mohamed.devz.feature.report.presentation.ReportAction
import com.mohamed.devz.feature.report.presentation.ReportTarget
import com.mohamed.devz.feature.report.presentation.ReportViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ReportViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var reportRepository: ReportRepository
    private lateinit var userPreferencesRepository: UserPreferencesRepository
    private lateinit var accountRepository: AccountRepository
    private lateinit var notificationRepository: NotificationRepository
    private lateinit var notificationTypeRepository: NotificationTypeRepository
    private lateinit var fcmPushSender: FcmPushSender

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        reportRepository = mockk()
        userPreferencesRepository = mockk()
        accountRepository = mockk()
        notificationRepository = mockk()
        notificationTypeRepository = mockk()
        fcmPushSender = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `duplicate insert conflict is shown as already reported`() = runTest(testDispatcher) {
        coEvery { userPreferencesRepository.observeCurrentAccountId() } returns MutableStateFlow(1)
        coEvery { reportRepository.getByReporterAndTarget(1, "question", 10) } returns Result.Success(null)
        coEvery { reportRepository.insert(any()) } returns Result.Error(Error.Conflict)

        val viewModel = ReportViewModel(
            reportRepository, userPreferencesRepository, accountRepository,
            notificationRepository, notificationTypeRepository, fcmPushSender
        )
        viewModel.onAction(ReportAction.ReasonSelected("Spam"))
        viewModel.onAction(ReportAction.Submit(ReportTarget("question", 10, "Preview")))
        advanceUntilIdle()

        val error = viewModel.uiState.value.error as UiText.DynamicString
        assertEquals("You have already reported this.", error.value)
        assertFalse(viewModel.uiState.value.isSubmitting)
    }
}

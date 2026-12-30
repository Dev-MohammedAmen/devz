package com.mohamed.devz.splash

import android.os.Looper
import androidx.compose.ui.test.junit4.createComposeRule
import com.mohamed.devz.feature.core.domain.model.Account
import com.mohamed.devz.feature.core.domain.repository.AccountRepository
import com.mohamed.devz.feature.core.domain.repository.UserPreferencesRepository
import com.mohamed.devz.feature.core.domain.util.Error
import com.mohamed.devz.feature.core.domain.util.Result
import com.mohamed.devz.feature.splash.presentation.SplashScreen
import com.mohamed.devz.feature.splash.presentation.SplashViewModel
import com.mohamed.devz.gallery.GalleryTestApp
import com.mohamed.devz.ui.theme.DevzTheme
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

/** The splash must leave when the scene and the account check are both done, in any order. */
@RunWith(RobolectricTestRunner::class)
@Config(application = GalleryTestApp::class, sdk = [34])
class SplashScreenTest {

    @get:Rule
    val compose = createComposeRule()

    private val accountAnswer = CompletableDeferred<Result<Account, Error>>()
    private val accountRepository = mockk<AccountRepository> {
        coEvery { getById(7) } coAnswers { accountAnswer.await() }
    }
    private val userPreferencesRepository = mockk<UserPreferencesRepository> {
        every { observeIsFirstTime() } returns MutableStateFlow(false)
        every { observeIsLoggedIn() } returns MutableStateFlow(true)
        every { observeCurrentAccountId() } returns MutableStateFlow(7)
    }
    private val visited = mutableListOf<String>()

    private fun showSplash() {
        compose.mainClock.autoAdvance = false
        val viewModel = SplashViewModel(userPreferencesRepository, accountRepository)
        compose.setContent {
            DevzTheme {
                SplashScreen(
                    navigateToOnboarding = { visited += "onboarding" },
                    navigateToAuth = { visited += "auth" },
                    navigateToHome = { visited += "home" },
                    navigateToBanned = { visited += "banned" },
                    viewModel = viewModel,
                )
            }
        }
        passTime(100)
    }

    private fun passTime(millis: Long) {
        compose.mainClock.advanceTimeBy(millis)
        shadowOf(Looper.getMainLooper()).idle()
        compose.mainClock.advanceTimeByFrame()
    }

    @Test
    fun `account check starts with the scene and a fast answer waits for its end`() {
        accountAnswer.complete(Result.Error(Error.Network))
        showSplash()
        coVerify(exactly = 1) { accountRepository.getById(7) }

        passTime(900)
        assertEquals(emptyList<String>(), visited)

        passTime(600)
        assertEquals(listOf("home"), visited)
    }

    @Test
    fun `slow answer keeps the splash alive and then leaves once`() {
        showSplash()
        repeat(10) { passTime(1_000) }
        assertEquals(emptyList<String>(), visited)

        accountAnswer.complete(Result.Error(Error.Network))
        repeat(3) { passTime(50) }
        assertEquals(listOf("home"), visited)
    }
}

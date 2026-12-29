package com.mohamed.devz.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mohamed.devz.gallery.GalleryTestApp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Drives a real NavHost over the real [Route]s, with stub screens. */
@RunWith(RobolectricTestRunner::class)
@Config(application = GalleryTestApp::class, sdk = [34], qualifiers = "w411dp-h891dp-420dpi")
class NavTransitionsTest {

    @get:Rule
    val compose = createComposeRule()

    private lateinit var navController: NavHostController

    private fun setHost(direction: LayoutDirection = LayoutDirection.Ltr) {
        compose.setContent {
            CompositionLocalProvider(LocalLayoutDirection provides direction) {
                navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = Route.Home,
                    enterTransition = { devzEnter() },
                    exitTransition = { devzExit() },
                    popEnterTransition = { devzPopEnter() },
                    popExitTransition = { devzPopExit() },
                ) {
                    composable<Route.Home> { Page("home") }
                    composable<Route.Auth> { Page("auth") }
                    composable<Route.QuestionDetails> { Page("details") }
                    composable<Route.AddEditQuestion> { Page("editor") }
                }
            }
        }
        compose.waitForIdle()
        compose.mainClock.autoAdvance = false
    }

    @Composable
    private fun Page(tag: String) = Box(Modifier.fillMaxSize().testTag(tag))

    /** Starts [action] and stops the clock while the transition is still running. */
    private fun midway(action: NavHostController.() -> Unit) {
        compose.runOnUiThread { navController.action() }
        repeat(5) { compose.mainClock.advanceTimeByFrame() }
    }

    private fun bounds(tag: String) = compose.onNodeWithTag(tag).getUnclippedBoundsInRoot()

    private fun assertSettled(tag: String) {
        compose.mainClock.advanceTimeBy(1_000)
        assertEquals(0f, bounds(tag).left.value, 0.5f)
        assertEquals(0f, bounds(tag).top.value, 0.5f)
    }

    @Test
    fun `routes are classified by their relation to the opener`() {
        setHost()
        assertEquals(NavMotion.ROOT, navController.currentDestination?.navMotion())
        compose.runOnUiThread { navController.navigate(Route.QuestionDetails(1)) }
        assertEquals(NavMotion.DETAIL, navController.currentDestination?.navMotion())
        compose.runOnUiThread { navController.navigate(Route.AddEditQuestion(null)) }
        assertEquals(NavMotion.TASK, navController.currentDestination?.navMotion())
    }

    @Test
    fun `detail enters from the end edge and leaves the same way`() {
        setHost()
        midway { navigate(Route.QuestionDetails(1)) }
        assertTrue(bounds("details").left > 0.dp)
        assertSettled("details")

        midway { popBackStack() }
        assertTrue(bounds("details").left > 0.dp)
        assertSettled("home")
    }

    @Test
    fun `detail direction is mirrored in rtl`() {
        setHost(LayoutDirection.Rtl)
        midway { navigate(Route.QuestionDetails(1)) }
        assertTrue(bounds("details").left < 0.dp)
        assertSettled("details")
    }

    @Test
    fun `task rises from the bottom without moving sideways`() {
        setHost()
        midway { navigate(Route.AddEditQuestion(null)) }
        assertTrue(bounds("editor").top > 0.dp)
        assertEquals(0f, bounds("editor").left.value, 0.5f)
        assertSettled("editor")
    }

    @Test
    fun `replacing a root destination settles on the new one`() {
        setHost()
        midway { popBackStack(); navigate(Route.Auth) }
        assertSettled("auth")
        compose.onNodeWithTag("home").assertDoesNotExist()
    }
}

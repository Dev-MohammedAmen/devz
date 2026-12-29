package com.mohamed.devz.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.mohamed.devz.ui.motion.fadeThroughEnter
import com.mohamed.devz.ui.motion.fadeThroughExit
import com.mohamed.devz.ui.motion.recedeEnter
import com.mohamed.devz.ui.motion.recedeExit
import com.mohamed.devz.ui.motion.sharedAxisEnter
import com.mohamed.devz.ui.motion.sharedAxisExit
import com.mohamed.devz.ui.motion.sheetEnter
import com.mohamed.devz.ui.motion.sheetExit

/** How a destination relates to the screen that opened it; decides how it moves. */
internal enum class NavMotion {
    /** App-level states that replace each other: splash, onboarding, auth, home, banned. */
    ROOT,

    /** Self-contained tasks: ask a question, post a job, edit the profile. */
    TASK,

    /** Everything that drills one level deeper. */
    DETAIL,
}

internal fun NavDestination.navMotion(): NavMotion = when {
    hasRoute<Route.Splash>() ||
        hasRoute<Route.Onboarding>() ||
        hasRoute<Route.Auth>() ||
        hasRoute<Route.Home>() ||
        hasRoute<Route.PendingApproval>() ||
        hasRoute<Route.Banned>() -> NavMotion.ROOT

    hasRoute<Route.AddEditQuestion>() ||
        hasRoute<Route.PostJob>() ||
        hasRoute<Route.EditProfile>() -> NavMotion.TASK

    else -> NavMotion.DETAIL
}

private typealias NavScope = AnimatedContentTransitionScope<NavBackStackEntry>

// Forward: the opened screen decides. Back: the closed screen decides, so it
// always leaves the way it came in.

internal fun NavScope.devzEnter(): EnterTransition =
    when (targetState.destination.navMotion()) {
        NavMotion.ROOT -> fadeThroughEnter()
        NavMotion.TASK -> sheetEnter()
        NavMotion.DETAIL -> sharedAxisEnter(forward = true)
    }

internal fun NavScope.devzExit(): ExitTransition =
    when (targetState.destination.navMotion()) {
        NavMotion.ROOT -> fadeThroughExit()
        NavMotion.TASK -> recedeExit()
        NavMotion.DETAIL -> sharedAxisExit(forward = true)
    }

internal fun NavScope.devzPopEnter(): EnterTransition =
    when (initialState.destination.navMotion()) {
        NavMotion.ROOT -> fadeThroughEnter()
        NavMotion.TASK -> recedeEnter()
        NavMotion.DETAIL -> sharedAxisEnter(forward = false)
    }

internal fun NavScope.devzPopExit(): ExitTransition =
    when (initialState.destination.navMotion()) {
        NavMotion.ROOT -> fadeThroughExit()
        NavMotion.TASK -> sheetExit()
        NavMotion.DETAIL -> sharedAxisExit(forward = false)
    }

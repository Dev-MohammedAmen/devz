package com.mohamed.devz.ui.motion

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import com.mohamed.devz.ui.theme.DevzMotion

/** Fraction of the container a page travels; the fade hides the remaining distance. */
private const val AXIS_DIVISOR = 8
private const val SHEET_DIVISOR = 6

/**
 * Lateral movement between two pages of the same hierarchy (list → detail, tab → tab).
 * [SlideDirection.Start]/[SlideDirection.End] mirror automatically in RTL.
 */
fun AnimatedContentTransitionScope<*>.sharedAxisEnter(forward: Boolean): EnterTransition =
    slideIntoContainer(
        towards = if (forward) SlideDirection.Start else SlideDirection.End,
        animationSpec = tween(DevzMotion.SLOW, easing = DevzMotion.Enter),
        initialOffset = { it / AXIS_DIVISOR },
    ) + fadeIn(tween(DevzMotion.MEDIUM, delayMillis = DevzMotion.FAST / 3, easing = LinearOutSlowInEasing))

fun AnimatedContentTransitionScope<*>.sharedAxisExit(forward: Boolean): ExitTransition =
    slideOutOfContainer(
        towards = if (forward) SlideDirection.Start else SlideDirection.End,
        animationSpec = tween(DevzMotion.SLOW, easing = DevzMotion.Enter),
        targetOffset = { it / AXIS_DIVISOR },
    ) + fadeOut(tween(DevzMotion.FAST))

/** Task screens (editor, forms) rise from the bottom and fall back when dismissed. */
fun AnimatedContentTransitionScope<*>.sheetEnter(): EnterTransition =
    slideIntoContainer(
        towards = SlideDirection.Up,
        animationSpec = tween(DevzMotion.SLOW, easing = DevzMotion.Enter),
        initialOffset = { it / SHEET_DIVISOR },
    ) + fadeIn(tween(DevzMotion.MEDIUM, delayMillis = DevzMotion.FAST / 2, easing = LinearOutSlowInEasing))

fun AnimatedContentTransitionScope<*>.sheetExit(): ExitTransition =
    slideOutOfContainer(
        towards = SlideDirection.Down,
        animationSpec = tween(DevzMotion.MEDIUM, easing = DevzMotion.Exit),
        targetOffset = { it / SHEET_DIVISOR },
    ) + fadeOut(tween(DevzMotion.FAST))

/** Unrelated destinations (splash → auth → home) cross-dissolve with a slight scale. */
fun fadeThroughEnter(): EnterTransition =
    fadeIn(tween(DevzMotion.MEDIUM, delayMillis = DevzMotion.FAST)) +
        scaleIn(
            animationSpec = tween(DevzMotion.SLOW, delayMillis = DevzMotion.FAST, easing = DevzMotion.Enter),
            initialScale = 0.96f,
        )

fun fadeThroughExit(): ExitTransition = fadeOut(tween(DevzMotion.FAST))

/** The page underneath a rising sheet recedes slightly, then comes back. */
fun recedeExit(): ExitTransition =
    fadeOut(tween(DevzMotion.FAST)) +
        scaleOut(tween(DevzMotion.SLOW, easing = DevzMotion.Standard), targetScale = 0.97f)

fun recedeEnter(): EnterTransition =
    fadeIn(tween(DevzMotion.MEDIUM, delayMillis = DevzMotion.FAST / 2, easing = LinearOutSlowInEasing)) +
        scaleIn(tween(DevzMotion.SLOW, easing = DevzMotion.Enter), initialScale = 0.97f)

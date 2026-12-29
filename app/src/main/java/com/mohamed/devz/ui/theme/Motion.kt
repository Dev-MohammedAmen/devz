package com.mohamed.devz.ui.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing

/**
 * Central motion scale (durations in ms + easings). Every screen, tab and list
 * animation reads from here so the whole app moves with one rhythm.
 *
 * Compose already honours the system "Remove animations" setting for these specs.
 */
object DevzMotion {
    const val FAST = 120
    const val MEDIUM = 240
    const val SLOW = 360

    /** Delay between two consecutive list items during a staggered entrance. */
    const val STAGGER = 40

    /** Elements entering the screen: quick start, soft landing. */
    val Enter: Easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)

    /** Elements leaving the screen: gentle start, fast finish. */
    val Exit: Easing = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)

    /** Elements that stay on screen and only change size, colour or position. */
    val Standard: Easing = CubicBezierEasing(0.2f, 0f, 0f, 1f)
}

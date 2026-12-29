package com.mohamed.devz.ui.motion

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier

/** Provided around the NavHost; null in previews and isolated screens. */
@OptIn(ExperimentalSharedTransitionApi::class)
val LocalSharedTransitionScope = compositionLocalOf<SharedTransitionScope?> { null }

/** Provided by each destination that takes part in a shared transition. */
val LocalDestinationScope = compositionLocalOf<AnimatedVisibilityScope?> { null }

private const val LOGO_KEY = "devz-logo"

/**
 * Marks a logo as the same object across destinations, so it travels from one place
 * to the next instead of cross-fading. Put it before the size modifier. Does nothing
 * outside a shared transition.
 */
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun Modifier.sharedLogo(): Modifier {
    val sharedScope = LocalSharedTransitionScope.current ?: return this
    val destinationScope = LocalDestinationScope.current ?: return this
    return with(sharedScope) {
        this@sharedLogo.sharedElement(
            rememberSharedContentState(LOGO_KEY),
            destinationScope,
            boundsTransform = { _, _ ->
                spring(dampingRatio = 0.82f, stiffness = Spring.StiffnessMediumLow)
            },
        )
    }
}

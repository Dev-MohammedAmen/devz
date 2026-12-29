package com.mohamed.devz.ui.motion

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.mohamed.devz.ui.theme.DevzMotion

/** Items past this index appear immediately, so scrolling never waits on an animation. */
private const val MAX_STAGGERED_ITEMS = 6
private val EntranceOffset = 20.dp

/**
 * Fades and lifts the element into place the first time it is shown. Consecutive
 * [index] values are staggered. The entrance is not replayed when the user scrolls
 * back or returns from another screen.
 */
@Composable
fun Modifier.entrance(index: Int = 0): Modifier {
    var played by rememberSaveable { mutableStateOf(index >= MAX_STAGGERED_ITEMS) }
    val progress = remember { Animatable(if (played) 1f else 0f) }

    LaunchedEffect(Unit) {
        if (!played) {
            played = true
            progress.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = DevzMotion.SLOW,
                    delayMillis = index * DevzMotion.STAGGER,
                    easing = DevzMotion.Enter,
                ),
            )
        }
    }

    return graphicsLayer {
        alpha = progress.value
        translationY = (1f - progress.value) * EntranceOffset.toPx()
    }
}

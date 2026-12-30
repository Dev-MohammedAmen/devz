package com.mohamed.devz.ui.motion

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.mohamed.devz.ui.theme.DevzMotion
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * Lets a floating bar step aside while the user reads down a list and return as soon as
 * they scroll back. Attach [connection] to a parent of the list and move the bar by
 * [hiddenFraction] (0 = shown, 1 = hidden).
 */
@Stable
class HideOnScrollState(
    private val scope: CoroutineScope,
    private val threshold: Float,
) {
    private val hidden = Animatable(0f)
    private var isHidden = false
    private var travelled = 0f

    val hiddenFraction: Float get() = hidden.value

    val connection = object : NestedScrollConnection {
        override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
            // Only real list movement counts, so short lists never hide the bar.
            val delta = consumed.y
            if (delta != 0f) {
                travelled = if (delta > 0f == travelled > 0f) travelled + delta else delta
                if (travelled < -threshold) animateTo(hide = true)
                if (travelled > threshold / 2) animateTo(hide = false)
            }
            return Offset.Zero
        }
    }

    fun show() {
        travelled = 0f
        animateTo(hide = false)
    }

    private fun animateTo(hide: Boolean) {
        if (hide == isHidden) return
        isHidden = hide
        scope.launch {
            hidden.animateTo(if (hide) 1f else 0f, tween(DevzMotion.SLOW, easing = DevzMotion.Standard))
        }
    }
}

@Composable
fun rememberHideOnScrollState(): HideOnScrollState {
    val scope = rememberCoroutineScope()
    val threshold = with(LocalDensity.current) { 32.dp.toPx() }
    return remember(scope, threshold) { HideOnScrollState(scope, threshold) }
}

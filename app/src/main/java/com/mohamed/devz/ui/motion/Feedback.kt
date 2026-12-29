package com.mohamed.devz.ui.motion

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.mohamed.devz.ui.theme.DevzMotion
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private const val BURST_PARTICLES = 8
private const val BURST_MILLIS = 520

/**
 * Pops the element and throws a small ring of particles when [active] turns on.
 * Stays quiet on first display and when it turns off.
 */
@Composable
fun Modifier.celebrate(active: Boolean, color: Color): Modifier {
    val progress = remember { Animatable(1f) }
    var wasActive by remember { mutableStateOf(active) }

    LaunchedEffect(active) {
        val shouldPlay = active && !wasActive
        wasActive = active
        if (shouldPlay) {
            progress.snapTo(0f)
            progress.animateTo(1f, tween(BURST_MILLIS, easing = LinearEasing))
        }
    }

    return this
        .drawBehind {
            val time = progress.value
            if (time >= 1f) return@drawBehind
            val spread = DevzMotion.Enter.transform(time)
            val fade = 1f - time
            val reach = size.minDimension / 2 + 9.dp.toPx() * spread
            drawCircle(color, reach * 0.9f, alpha = 0.5f * fade, style = Stroke(2.dp.toPx() * fade))
            repeat(BURST_PARTICLES) { index ->
                val angle = 2 * PI * index / BURST_PARTICLES
                drawCircle(
                    color = color,
                    radius = 1.8.dp.toPx() * fade,
                    center = center + Offset(cos(angle).toFloat(), sin(angle).toFloat()) * reach,
                    alpha = fade,
                )
            }
        }
        .graphicsLayer {
            val time = progress.value
            val scale = if (time >= 1f) 1f else 1f + 0.38f * sin(PI * time).toFloat()
            scaleX = scale
            scaleY = scale
        }
}

/** Text whose changes roll like an odometer: up when the number grows, down when it drops. */
@Composable
fun RollingText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    style: TextStyle = LocalTextStyle.current,
) {
    AnimatedContent(
        targetState = text,
        transitionSpec = {
            val grows = (targetState.toIntOrNull() ?: 0) >= (initialState.toIntOrNull() ?: 0)
            val enter = slideInVertically(tween(DevzMotion.MEDIUM, easing = DevzMotion.Enter)) {
                if (grows) it else -it
            } + fadeIn(tween(DevzMotion.MEDIUM))
            val exit = slideOutVertically(tween(DevzMotion.MEDIUM, easing = DevzMotion.Enter)) {
                if (grows) -it else it
            } + fadeOut(tween(DevzMotion.FAST))
            enter togetherWith exit using SizeTransform(clip = false)
        },
        modifier = modifier,
        label = "rollingText",
    ) { value ->
        Text(text = value, color = color, style = style, maxLines = 1)
    }
}

/**
 * Counts the leading number of [value] up from zero the first time it is shown and
 * keeps any suffix ("72%"). Values without a leading number are shown as they are.
 */
@Composable
fun CountUpText(
    value: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    style: TextStyle = LocalTextStyle.current,
) {
    val digits = value.takeWhile { it in '0'..'9' }
    val target = digits.toIntOrNull()
    var played by rememberSaveable { mutableStateOf(false) }
    val progress = remember { Animatable(if (played) 1f else 0f) }

    LaunchedEffect(Unit) {
        played = true
        progress.animateTo(1f, tween(durationMillis = 900, easing = DevzMotion.Enter))
    }

    val shown = when {
        target == null || progress.value >= 1f -> value
        else -> (target * progress.value).roundToInt().toString() + value.drop(digits.length)
    }
    Text(text = shown, modifier = modifier, color = color, style = style, maxLines = 1)
}

/** A single light sweep across the element shortly after it appears. */
@Composable
fun Modifier.sheen(enabled: Boolean = true): Modifier {
    if (!enabled) return this
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        progress.animateTo(1f, tween(durationMillis = 900, delayMillis = 500, easing = DevzMotion.Standard))
    }
    return drawWithContent {
        drawContent()
        val time = progress.value
        if (time > 0f && time < 1f) {
            val band = size.width * 0.35f
            val x = -band + (size.width + 2 * band) * time
            drawRect(
                Brush.linearGradient(
                    colors = listOf(Color.Transparent, Color.White.copy(alpha = 0.38f), Color.Transparent),
                    start = Offset(x - band / 2, 0f),
                    end = Offset(x + band / 2, size.height),
                )
            )
        }
    }
}

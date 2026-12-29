package com.mohamed.devz.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseOutBack
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.progressSemantics
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.mohamed.devz.ui.theme.DevzBrand
import com.mohamed.devz.ui.theme.DevzMotion
import kotlin.math.hypot

/**
 * One frame of the devZ mark. The glyph is a terminal prompt (`>_`) that becomes the
 * letter Z: the chevron opens into the top bar and diagonal, the cursor is the base.
 *
 * @param trimStart where the stroke starts, as a fraction of its length (used to erase it).
 * @param trimEnd where the stroke ends, as a fraction of its length (used to draw it).
 * @param morph 0 = prompt chevron, 1 = letter Z. May overshoot slightly.
 * @param cursor opacity of the cursor bar.
 */
@Immutable
data class LogoPose(
    val trimStart: Float = 0f,
    val trimEnd: Float = 1f,
    val morph: Float = 1f,
    val cursor: Float = 1f,
) {
    companion object {
        val Rest = LogoPose()

        /** The full story over [progress] 0..1: draw the prompt, blink, become a Z. */
        fun intro(progress: Float): LogoPose = LogoPose(
            trimEnd = progress.phase(0f, 0.34f, DevzMotion.Standard),
            morph = progress.phase(PROMPT_READY, 1f, EaseOutBack),
            cursor = when {
                progress < 0.32f -> 0f
                progress in 0.42f..0.50f -> 0f
                else -> 1f
            },
        )

        /** Endless variant: the stroke chases its own tail while the cursor blinks. */
        fun loading(progress: Float): LogoPose = LogoPose(
            trimStart = progress.phase(0.62f, 1f, DevzMotion.Standard),
            trimEnd = progress.phase(0f, 0.38f, DevzMotion.Standard),
            morph = progress.phase(0.22f, 0.58f, DevzMotion.Standard),
            cursor = if (progress in 0.30f..0.52f || progress in 0.62f..0.84f) 1f else 0.15f,
        )
    }
}

/** Point of [LogoPose.intro] at which the complete prompt is on screen. */
private const val PROMPT_READY = 0.56f
private const val INTRO_MILLIS = 1_250

/** Maps the [start]..[end] slice of a 0..1 progress onto its own eased 0..1 range. */
internal fun Float.phase(start: Float, end: Float, easing: Easing = LinearEasing): Float =
    easing.transform(((this - start) / (end - start)).coerceIn(0f, 1f))

/**
 * The devZ app mark: gradient glyph on an ink tile. Drawn as vectors, so it stays
 * sharp at any size. The tile is dark in both themes, like the launcher icon.
 *
 * [pose] is read while drawing, so animating it never recomposes.
 */
@Composable
fun DevzLogo(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    contentDescription: String? = null,
    pose: () -> LogoPose = { LogoPose.Rest },
) {
    val semantics = if (contentDescription != null) {
        Modifier.semantics {
            this.contentDescription = contentDescription
            role = Role.Image
        }
    } else {
        Modifier
    }
    Canvas(modifier = modifier.size(size).then(semantics)) {
        drawTile()
        drawMark(pose())
    }
}

/** Plays the prompt → Z change once, each time the logo comes on screen. */
@Composable
fun rememberLogoGreeting(): () -> LogoPose {
    val progress = remember { Animatable(PROMPT_READY) }
    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = ((1f - PROMPT_READY) * INTRO_MILLIS).toInt(),
                delayMillis = DevzMotion.MEDIUM,
                easing = LinearEasing,
            ),
        )
    }
    return { LogoPose.intro(progress.value) }
}

/** Branded replacement for a full-screen spinner. */
@Composable
fun DevzLoader(
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
) {
    val transition = rememberInfiniteTransition(label = "logoLoader")
    val progress = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1_700, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "logoLoaderProgress",
    )
    DevzLogo(
        modifier = modifier.progressSemantics(),
        size = size,
        pose = { LogoPose.loading(progress.value) },
    )
}

// ── Drawing ──────────────────────────────────────────────────────────────────
// Geometry lives on a 100 × 100 grid; ic_launcher_foreground.xml uses the same one.

private val PromptPoints = listOf(Offset(30f, 31f), Offset(55f, 50f), Offset(30f, 69f))
private val LetterPoints = listOf(Offset(29f, 31f), Offset(69f, 31f), Offset(31f, 69f))
private const val CURSOR_Y = 69f
private const val STROKE = 12f

/**
 * Stroke widths, relative to the glyph, that stack up under it: a glow without a blur
 * pass. Many faint layers keep the falloff smooth at splash size.
 */
private val GlowWidths = List(10) { 1.15f + 0.19f * it }
private const val GLOW_ALPHA = 0.032f

private fun DrawScope.drawTile() {
    val side = size.minDimension
    val radius = CornerRadius(side * 0.27f)
    drawRoundRect(
        brush = Brush.radialGradient(
            colors = listOf(DevzBrand.TileLight, DevzBrand.TileDark),
            center = Offset(side * 0.28f, side * 0.15f),
            radius = side * 0.97f,
        ),
        cornerRadius = radius,
    )
    val hairline = (side * 0.014f).coerceAtLeast(1f)
    drawRoundRect(
        brush = Brush.linearGradient(
            colors = DevzBrand.Gradient,
            end = Offset(side, side),
        ),
        topLeft = Offset(hairline / 2, hairline / 2),
        size = Size(side - hairline, side - hairline),
        cornerRadius = radius,
        alpha = 0.5f,
        style = Stroke(hairline),
    )
}

private fun DrawScope.drawMark(pose: LogoPose) {
    val unit = size.minDimension / 100f
    val (a, b, c) = PromptPoints.zip(LetterPoints) { prompt, letter ->
        Offset(
            x = lerp(prompt.x, letter.x, pose.morph) * unit,
            y = lerp(prompt.y, letter.y, pose.morph) * unit,
        )
    }
    val brush = Brush.linearGradient(
        colors = DevzBrand.Gradient,
        start = Offset(26f, 26f) * unit,
        end = Offset(72f, 74f) * unit,
    )
    val stroke = STROKE * unit

    if (pose.trimEnd > pose.trimStart) {
        val path = trimmedPath(a, b, c, pose.trimStart, pose.trimEnd)
        GlowWidths.forEach { width ->
            drawPath(path, brush, GLOW_ALPHA, Stroke(stroke * width, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        drawPath(path, brush, style = Stroke(stroke, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }

    if (pose.cursor > 0f) {
        val start = Offset(lerp(58f, 53f, pose.morph), CURSOR_Y) * unit
        val end = Offset(lerp(73f, 71f, pose.morph), CURSOR_Y) * unit
        GlowWidths.take(6).forEach { width ->
            drawLine(DevzBrand.Cyan, start, end, stroke * width, StrokeCap.Round, alpha = GLOW_ALPHA * pose.cursor)
        }
        drawLine(DevzBrand.Cursor, start, end, stroke, StrokeCap.Round, alpha = pose.cursor)
    }
}

/** The part of the a → b → c polyline between two fractions of its length. */
private fun trimmedPath(a: Offset, b: Offset, c: Offset, start: Float, end: Float): Path {
    val first = hypot(b.x - a.x, b.y - a.y)
    val second = hypot(c.x - b.x, c.y - b.y)
    val from = start * (first + second)
    val to = end * (first + second)

    fun pointAt(distance: Float): Offset =
        if (distance <= first) a + (b - a) * (distance / first)
        else b + (c - b) * ((distance - first) / second)

    val head = pointAt(from)
    val tail = pointAt(to)
    return Path().apply {
        moveTo(head.x, head.y)
        if (from < first && to > first) lineTo(b.x, b.y)
        lineTo(tail.x, tail.y)
    }
}

@Preview
@Composable
private fun PreviewDevzLogo() {
    Row {
        DevzLogo(size = 96.dp, pose = { LogoPose.intro(PROMPT_READY) })
        DevzLogo(size = 96.dp)
    }
}

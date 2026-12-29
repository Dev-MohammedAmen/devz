package com.mohamed.devz.feature.splash.presentation

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseOutBack
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.mohamed.devz.R
import com.mohamed.devz.feature.splash.presentation.SplashViewModel.SplashEvent
import com.mohamed.devz.ui.components.BrandBackground
import com.mohamed.devz.ui.components.DevzLogo
import com.mohamed.devz.ui.components.LogoPose
import com.mohamed.devz.ui.components.phase
import com.mohamed.devz.ui.motion.sharedLogo
import com.mohamed.devz.ui.theme.DevzMotion
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.extendedColors
import kotlin.math.roundToInt

@Composable
fun SplashScreen(
    navigateToOnboarding: () -> Unit,
    navigateToAuth: () -> Unit,
    navigateToHome: () -> Unit,
    navigateToBanned: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SplashViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.splashEvent.collect { event ->
            when (event) {
                SplashEvent.NavigateToOnboarding -> navigateToOnboarding()
                SplashEvent.NavigateToAuth -> navigateToAuth()
                SplashEvent.NavigateToHome -> navigateToHome()
                SplashEvent.NavigateToBanned -> navigateToBanned()
            }
        }
    }

    SplashContent(
        modifier = modifier,
        onAnimationFinished = { viewModel.onAction(SplashAction.DecideWhereToGoAction) },
    )
}

private const val SPLASH_MILLIS = 1_900
private const val WORDMARK = "devZ"

/**
 * The opening scene, driven by one 0..1 clock so every part stays in step: the tile
 * lands, the prompt is typed and turns into the Z, a ring marks that moment, then the
 * wordmark and tagline follow.
 */
@Composable
fun SplashContent(
    modifier: Modifier = Modifier,
    onAnimationFinished: () -> Unit,
) {
    val clock = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        clock.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = SPLASH_MILLIS, easing = LinearEasing)
        )
        onAnimationFinished()
    }

    BrandBackground(
        modifier = modifier,
        accentCenter = Offset(0.5f, 0.42f),
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val ringColor = MaterialTheme.colorScheme.primary
            Box(
                modifier = Modifier.drawBehind {
                    val ring = clock.value.phase(0.50f, 0.92f, DevzMotion.Enter)
                    if (ring > 0f && ring < 1f) {
                        val base = size.minDimension / 2
                        drawCircle(
                            color = ringColor,
                            radius = base * (1f + 0.9f * ring),
                            alpha = 0.45f * (1f - ring),
                            style = Stroke(2.dp.toPx()),
                        )
                        drawCircle(
                            color = ringColor,
                            radius = base * (1f + 0.5f * ring),
                            alpha = 0.10f * (1f - ring),
                        )
                    }
                },
            ) {
                DevzLogo(
                    modifier = Modifier
                        .sharedLogo()
                        .graphicsLayer {
                            val landing = 0.6f + 0.4f * clock.value.phase(0f, 0.24f, EaseOutBack)
                            scaleX = landing
                            scaleY = landing
                            alpha = clock.value.phase(0f, 0.10f)
                        },
                    size = 128.dp,
                    contentDescription = stringResource(R.string.splash_logo_desc),
                    pose = { LogoPose.intro(clock.value.phase(0.08f, 0.70f)) },
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            RisingWordmark(clock = { clock.value })
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TypedText(
                text = stringResource(R.string.splash_tagline),
                progress = { clock.value.phase(0.68f, 0.96f) },
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = stringResource(R.string.splash_version),
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                fontSize = 10.sp,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.graphicsLayer { alpha = clock.value.phase(0.80f, 1f) },
            )
        }
    }
}

/** The wordmark, one letter after the other. Always left-to-right: it is a Latin name. */
@Composable
private fun RisingWordmark(clock: () -> Float) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Row(modifier = Modifier.clearAndSetSemantics { contentDescription = WORDMARK }) {
            WORDMARK.forEachIndexed { index, letter ->
                val start = 0.52f + 0.05f * index
                val style = MaterialTheme.typography.displayMedium.copy(letterSpacing = 1.sp)
                Text(
                    text = letter.toString(),
                    style = if (letter == 'Z') {
                        style.copy(brush = MaterialTheme.extendedColors.brandBrush)
                    } else {
                        style.copy(color = MaterialTheme.colorScheme.onBackground)
                    },
                    modifier = Modifier.graphicsLayer {
                        val shown = clock().phase(start, start + 0.22f, DevzMotion.Enter)
                        alpha = shown
                        translationY = (1f - shown) * 26.dp.toPx()
                    },
                )
            }
        }
    }
}

/** Reveals [text] as if typed. The hidden rest keeps its space, so nothing shifts. */
@Composable
private fun TypedText(text: String, progress: () -> Float) {
    val visible by remember(text) {
        derivedStateOf { (text.length * progress()).roundToInt().coerceIn(0, text.length) }
    }
    Text(
        text = buildAnnotatedString {
            append(text.take(visible))
            withStyle(SpanStyle(color = Color.Transparent)) { append(text.drop(visible)) }
        },
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium,
        style = MaterialTheme.typography.titleSmall,
        modifier = Modifier.semantics { contentDescription = text },
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewSplashScreen() {
    DevzTheme {
        SplashContent(
            onAnimationFinished = {},
        )
    }
}
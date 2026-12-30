package com.mohamed.devz.feature.splash.presentation

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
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
import com.mohamed.devz.ui.theme.QBg
import kotlin.math.roundToInt
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.onSubscription

/**
 * Decides where to go while the opening scene plays, and leaves as soon as both are done.
 */
@Composable
fun SplashScreen(
    navigateToOnboarding: () -> Unit,
    navigateToAuth: () -> Unit,
    navigateToHome: () -> Unit,
    navigateToBanned: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SplashViewModel = hiltViewModel()
) {
    var destination by remember { mutableStateOf<SplashEvent?>(null) }
    var isSceneFinished by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        // The event is not replayed, so ask only once this collector is subscribed.
        viewModel.splashEvent
            .onSubscription { viewModel.onAction(SplashAction.DecideWhereToGoAction) }
            .collect { destination = it }
    }

    LaunchedEffect(destination, isSceneFinished) {
        if (!isSceneFinished) return@LaunchedEffect
        when (destination) {
            SplashEvent.NavigateToOnboarding -> navigateToOnboarding()
            SplashEvent.NavigateToAuth -> navigateToAuth()
            SplashEvent.NavigateToHome -> navigateToHome()
            SplashEvent.NavigateToBanned -> navigateToBanned()
            null -> Unit
        }
    }

    SplashContent(
        modifier = modifier,
        onAnimationFinished = { isSceneFinished = true },
    )
}

private const val SPLASH_MILLIS = 1_350
private const val WAITING_LOOP_MILLIS = 1_700
private const val WAITING_GRACE_MILLIS = 350L
private const val WORDMARK = "devZ"

/** Same size as the tile in ic_splash_logo.xml. */
private val LaunchLogoSize = 128.dp

// Resting places of the logo and wordmark, measured from the centre of the window.
private val LogoRise = 40.dp
private val WordmarkDrop = 78.dp

/**
 * First frame of the app, identical to the system launch screen, for the moment before
 * the saved theme is known.
 */
@Composable
fun LaunchPlaceholder() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(QBg),
        contentAlignment = Alignment.Center,
    ) {
        DevzLogo(size = LaunchLogoSize, pose = { LogoPose.Prompt })
    }
}

/**
 * The opening scene, driven by one 0..1 clock so every part stays in step. It takes over
 * from the system launch screen with the prompt in the same spot: the cursor blinks, the
 * prompt turns into the Z and rises, a ring marks that moment, then the wordmark and
 * tagline follow. If the app is still not ready, the logo keeps drawing itself.
 */
@Composable
fun SplashContent(
    modifier: Modifier = Modifier,
    onAnimationFinished: () -> Unit,
) {
    val clock = remember { Animatable(0f) }
    val waiting = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        clock.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = SPLASH_MILLIS, easing = LinearEasing)
        )
        onAnimationFinished()
        delay(WAITING_GRACE_MILLIS)
        waiting.animateTo(
            targetValue = 1f,
            animationSpec = infiniteRepeatable(tween(WAITING_LOOP_MILLIS, easing = LinearEasing)),
        )
    }

    // The scene is centred on the whole window, like the system launch screen; only the
    // texts at the bottom keep clear of the system bars.
    BrandBackground(accentCenter = Offset(0.5f, 0.42f)) {
        val ringColor = MaterialTheme.colorScheme.primary
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .offset {
                    val rise = clock.value.phase(0.34f, 0.74f, DevzMotion.Standard)
                    IntOffset(0, -(LogoRise.toPx() * rise).roundToInt())
                }
                .drawBehind {
                    val ring = clock.value.phase(0.38f, 0.92f, DevzMotion.Enter)
                    if (ring > 0f && ring < 1f) {
                        val base = size.minDimension / 2
                        drawCircle(
                            color = ringColor,
                            radius = base * (1f + 0.9f * ring),
                            alpha = 0.22f * (1f - ring),
                            style = Stroke(2.dp.toPx()),
                        )
                        drawCircle(
                            color = ringColor,
                            radius = base * (1f + 0.5f * ring),
                            alpha = 0.05f * (1f - ring),
                        )
                    }
                },
        ) {
            DevzLogo(
                modifier = Modifier.sharedLogo(),
                size = LaunchLogoSize,
                contentDescription = stringResource(R.string.splash_logo_desc),
                pose = {
                    if (waiting.value > 0f) {
                        LogoPose.loadingAfterIntro(waiting.value)
                    } else {
                        // From the finished prompt onwards: the system already showed it.
                        LogoPose.intro(lerp(0.36f, 1f, clock.value.phase(0f, 0.66f)))
                    }
                },
            )
        }

        RisingWordmark(
            clock = { clock.value },
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = WordmarkDrop),
        )

        Box(modifier = modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TypedText(
                    text = stringResource(R.string.splash_tagline),
                    progress = { clock.value.phase(0.60f, 0.94f) },
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = stringResource(R.string.splash_version),
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                    fontSize = 10.sp,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.graphicsLayer { alpha = clock.value.phase(0.76f, 1f) },
                )
            }
        }
    }
}

/** The wordmark, one letter after the other. Always left-to-right: it is a Latin name. */
@Composable
private fun RisingWordmark(clock: () -> Float, modifier: Modifier = Modifier) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Row(modifier = modifier.clearAndSetSemantics { contentDescription = WORDMARK }) {
            WORDMARK.forEachIndexed { index, letter ->
                val start = 0.44f + 0.06f * index
                val style = MaterialTheme.typography.displayMedium.copy(letterSpacing = 1.sp)
                Text(
                    text = letter.toString(),
                    style = if (letter == 'Z') {
                        style.copy(color = MaterialTheme.colorScheme.primary)
                    } else {
                        style.copy(color = MaterialTheme.colorScheme.onBackground)
                    },
                    modifier = Modifier.graphicsLayer {
                        val shown = clock().phase(start, start + 0.28f, DevzMotion.Enter)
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
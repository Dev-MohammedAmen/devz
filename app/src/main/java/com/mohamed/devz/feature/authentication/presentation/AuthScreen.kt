package com.mohamed.devz.feature.authentication.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.EaseInOutCubic
import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.tooling.preview.Preview
import com.mohamed.devz.feature.authentication.presentation.components.login_screen.presentation.LoginScreen
import com.mohamed.devz.feature.authentication.presentation.components.signup_screen.presentation.SignUpScreen
import com.mohamed.devz.ui.components.BrandBackground
import com.mohamed.devz.ui.motion.entrance
import com.mohamed.devz.ui.motion.sharedAxisEnter
import com.mohamed.devz.ui.motion.sharedAxisExit
import com.mohamed.devz.ui.theme.DevzTheme

@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    onLoginSuccess: () -> Unit,
    onRegisterSuccess: () -> Unit,
    onCompanyRegisterSuccess: () -> Unit = onRegisterSuccess,
    onBanned: () -> Unit

) {
    var index by remember { mutableIntStateOf(0) }

    val targetOffset = when (index) {
        0 -> Offset(0.5f, 0.45f)
        1 -> Offset(0.65f, 0.58f)
        else -> Offset(0.5f, 0.45f)
    }
    val animatedOffset by animateOffsetAsState(
        targetValue = targetOffset,
        animationSpec = tween(durationMillis = 800, easing = EaseInOutCubic),
        label = "gradientCenterAnimation"
    )

    BrandBackground(
        modifier = modifier,
        accentCenter = animatedOffset,
    ) {
        AnimatedContent(
            targetState = index,
            transitionSpec = {
                val forward = targetState > initialState
                sharedAxisEnter(forward) togetherWith sharedAxisExit(forward)
            },
            label = "auth_swap",
            modifier = Modifier
                .fillMaxSize()
                .entrance(),
        ) { target ->
            when (target) {
                0 -> LoginScreen(
                    onNavigateToRegister = { index = 1 },
                    onLoginSuccess = onLoginSuccess,
                    onBanned = onBanned
                )

                1 -> SignUpScreen(
                    onNavigateToLogin = { index = 0 },
                    onRegisterSuccess = onRegisterSuccess,
                    onCompanyRegisterSuccess = onCompanyRegisterSuccess,
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PrevAuth() {
    DevzTheme {
        AuthScreen(
            onLoginSuccess = {},
            onRegisterSuccess = {},
            onBanned = {}
        )
    }
}

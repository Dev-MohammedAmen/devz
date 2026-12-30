package com.mohamed.devz.feature.onboarding.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.mohamed.devz.R
import com.mohamed.devz.ui.theme.DevzTheme

@Composable
fun SecondScreen(isActive: Boolean = true) {
    OnboardingPage(
        titleIntro = stringResource(R.string.onboarding_code_intro),
        titleAccent = stringResource(R.string.onboarding_code_accent),
        body = stringResource(R.string.onboarding_code_body),
    ) { ReviewScene(isActive) }
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewSecondScreen() {
    DevzTheme {
        SecondScreen()
    }
}

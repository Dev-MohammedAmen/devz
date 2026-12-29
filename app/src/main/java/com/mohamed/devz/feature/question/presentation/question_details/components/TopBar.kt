package com.mohamed.devz.feature.question.presentation.question_details.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.mohamed.devz.R
import com.mohamed.devz.feature.report.presentation.ReportMenu
import com.mohamed.devz.ui.components.DevzTopBar

@Composable
fun TopBar(
    navigateUp: () -> Unit,
    onReport: (() -> Unit)? = null,
) {
    DevzTopBar(
        title = stringResource(R.string.details_breadcrumb_questions),
        onNavigateUp = navigateUp,
        actions = {
            if (onReport != null) {
                ReportMenu(onReport = onReport)
            }
        },
    )
}

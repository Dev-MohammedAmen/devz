package com.mohamed.devz.feature.profile.presentation.view_profile.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.mohamed.devz.ui.components.EmptyState

/** Empty profile tab; the shared empty state, sized by its content. */
@Composable
fun EmptyTabContent(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    EmptyState(
        icon = icon,
        title = title,
        message = subtitle,
        modifier = modifier,
        command = "devz log --me",
    )
}

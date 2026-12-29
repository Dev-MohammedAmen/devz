package com.mohamed.devz.feature.core.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.ui.components.DevzLogo
import com.mohamed.devz.ui.components.DevzWordmark
import com.mohamed.devz.ui.components.rememberLogoGreeting

/** Logo and wordmark at the top of the main tabs. The logo greets once per visit. */
@Composable
fun DevzBrandHeader(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        DevzLogo(size = 36.dp, pose = rememberLogoGreeting())
        DevzWordmark(fontSize = 20.sp)
    }
}

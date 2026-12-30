package com.mohamed.devz.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mohamed.devz.ui.motion.entrance
import com.mohamed.devz.ui.theme.spacing

/**
 * Full-area error state with a retry action. To be paired with
 * `result.error.toUIText().asString()` for the message.
 */
@Composable
fun ErrorState(
    message: String,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    retryLabel: String = "Retry",
) {
    Column(
        modifier = modifier.fillMaxSize().padding(MaterialTheme.spacing.xl).entrance(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        TerminalWindow(
            command = "devz sync",
            output = "exit 1",
            icon = Icons.Filled.CloudOff,
            outputColor = MaterialTheme.colorScheme.error,
            modifier = Modifier.widthIn(max = 320.dp),
        )
        Spacer(Modifier.height(MaterialTheme.spacing.xl))
        Text(
            text = message,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
        )
        if (onRetry != null) {
            Spacer(Modifier.height(MaterialTheme.spacing.xl))
            DevzButton(label = retryLabel, onClick = onRetry)
        }
    }
}
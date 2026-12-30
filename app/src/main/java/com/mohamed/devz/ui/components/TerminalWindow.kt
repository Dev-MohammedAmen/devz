package com.mohamed.devz.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.ui.theme.DevzMono
import com.mohamed.devz.ui.theme.DevzTheme
import com.mohamed.devz.ui.theme.extendedColors
import kotlin.math.roundToInt

private const val TYPING_MILLIS = 1_600

/**
 * A small terminal that types [command], prints [output] and waits. It illustrates
 * empty and error states; the words that matter sit in the text next to it, so screen
 * readers skip it and it is never translated.
 */
@Composable
fun TerminalWindow(
    command: String,
    output: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    outputColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    var played by rememberSaveable { mutableStateOf(false) }
    val clock = remember { Animatable(if (played) 1f else 0f) }
    LaunchedEffect(Unit) {
        played = true
        clock.animateTo(1f, tween(TYPING_MILLIS, easing = LinearEasing))
    }
    val typed by remember(command) {
        derivedStateOf { (command.length * clock.value.phase(0.10f, 0.52f)).roundToInt() }
    }
    val prompt = MaterialTheme.colorScheme.primary
    val lineStyle = TextStyle(
        fontFamily = DevzMono,
        fontSize = 13.sp,
        lineHeight = 21.sp,
        color = MaterialTheme.extendedColors.codeText,
    )

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Surface(
            modifier = modifier
                .fillMaxWidth()
                .clearAndSetSemantics {},
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.extendedColors.codeBackground,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    WindowDots()
                    Spacer(Modifier.weight(1f))
                    if (icon != null) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(color = prompt)) { append("> ") }
                            append(command.take(typed))
                        },
                        style = lineStyle,
                        maxLines = 1,
                    )
                    Text(
                        text = output,
                        style = lineStyle,
                        color = outputColor,
                        maxLines = 1,
                        modifier = Modifier.graphicsLayer {
                            alpha = if (clock.value >= 0.62f) 1f else 0f
                        },
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "> ", style = lineStyle, color = prompt)
                        Box(
                            modifier = Modifier
                                .graphicsLayer {
                                    // Two blinks, then it rests: an idle screen stays still.
                                    val time = clock.value
                                    alpha = if (time in 0.70f..0.78f || time in 0.86f..0.94f) 0f else 1f
                                }
                                .size(width = 12.dp, height = 3.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.tertiary),
                        )
                    }
                }
            }
        }
    }
}

/** The three window buttons, reduced to a quiet hint. */
@Composable
fun WindowDots() {
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        repeat(3) {
            Box(
                modifier = Modifier
                    .size(9.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceContainerHighest),
            )
        }
    }
}

@Preview
@Composable
private fun PreviewTerminalWindow() {
    DevzTheme { TerminalWindow(command = "devz feed --following", output = "0 questions") }
}

package com.mohamed.devz.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.ui.theme.extendedColors

/**
 * The "dev" + "Z" wordmark. Wraps the Latin run in an LTR override so the word
 * order stays correct inside RTL/Arabic layouts.
 */
@Composable
fun DevzWordmark(
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 28.sp,
    letterSpacing: TextUnit = 0.sp,
) {
    Text(
        modifier = modifier,
        text = buildAnnotatedString {
            append("\u202A")
            withStyle(
                SpanStyle(
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold,
                )
            ) { append("dev") }
            withStyle(
                SpanStyle(
                    brush = MaterialTheme.extendedColors.brandBrush,
                    fontWeight = FontWeight.Bold,
                )
            ) { append("Z") }
            append("\u202C")
        },
        fontSize = fontSize,
        letterSpacing = letterSpacing,
        style = MaterialTheme.typography.titleLarge,
    )
}

/**
 * Logo + [DevzWordmark] for the immersive entry screens. [logoModifier] targets the
 * logo alone, e.g. to share it with another destination.
 */
@Composable
fun BrandHero(
    modifier: Modifier = Modifier,
    logoSize: Dp = 48.dp,
    fontSize: TextUnit = 28.sp,
    logoModifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        DevzLogo(modifier = logoModifier, size = logoSize)
        DevzWordmark(fontSize = fontSize)
    }
}

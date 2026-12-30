package com.mohamed.devz.feature.question.presentation.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.feature.question.presentation.util.SyntaxLanguage
import com.mohamed.devz.feature.question.presentation.util.tokenize
import com.mohamed.devz.ui.theme.DevzMono
import com.mohamed.devz.ui.theme.SyntaxPalette
import com.mohamed.devz.ui.theme.extendedColors

/**
 * Highlighted code with a line-number gutter, always left to right. Long lines scroll
 * sideways when [scrollable], otherwise they are cut at the edge (for previews).
 */
@Composable
fun CodeLines(
    code: String,
    language: SyntaxLanguage,
    modifier: Modifier = Modifier,
    maxLines: Int = Int.MAX_VALUE,
    scrollable: Boolean = true,
) {
    val palette = MaterialTheme.extendedColors.codeSyntax
    val highlighted = remember(code, language, palette, maxLines) { highlight(code, language, palette, maxLines) }
    val gutter = remember(highlighted) {
        (1..highlighted.text.count { it == '\n' } + 1).joinToString("\n")
    }
    val style = TextStyle(fontFamily = DevzMono, fontSize = 12.sp, lineHeight = 20.sp)

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Row(modifier = modifier) {
            Text(
                text = gutter,
                style = style,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f),
                textAlign = TextAlign.End,
                modifier = Modifier
                    .padding(end = 12.dp)
                    .clearAndSetSemantics {},
            )
            Text(
                text = highlighted,
                style = style,
                color = MaterialTheme.extendedColors.codeText,
                softWrap = false,
                modifier = Modifier
                    .weight(1f)
                    .then(if (scrollable) Modifier.horizontalScroll(rememberScrollState()) else Modifier),
            )
        }
    }
}

private fun highlight(
    code: String,
    language: SyntaxLanguage,
    palette: SyntaxPalette,
    maxLines: Int,
): AnnotatedString {
    val full = buildAnnotatedString {
        tokenize(code, language, palette).forEach { token ->
            withStyle(SpanStyle(color = token.color)) { append(token.text) }
        }
    }
    var end = full.text.trimEnd().length
    var line = 0
    full.text.forEachIndexed { index, char ->
        if (char == '\n' && ++line == maxLines) end = minOf(end, index)
    }
    return full.subSequence(0, end)
}

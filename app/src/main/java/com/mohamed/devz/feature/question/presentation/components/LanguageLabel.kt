package com.mohamed.devz.feature.question.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mohamed.devz.ui.theme.DevzMono

/** Softened versions of the colours developers already know from code hosts. */
private val LanguageColors = mapOf(
    "kotlin" to Color(0xFFA98BE0),
    "java" to Color(0xFFC98A4B),
    "javascript" to Color(0xFFD9BC5A),
    "typescript" to Color(0xFF6C9BD2),
    "python" to Color(0xFF7BA3CC),
    "dart" to Color(0xFF5BB3AC),
    "flutter" to Color(0xFF5BB3AC),
    "swift" to Color(0xFFDD8A6C),
    "c" to Color(0xFF8C98A3),
    "c++" to Color(0xFFD586A0),
    "c#" to Color(0xFF86B070),
    "go" to Color(0xFF7CBFD0),
    "rust" to Color(0xFFCB9B7B),
    "php" to Color(0xFF9A9FD0),
    "ruby" to Color(0xFFC97C80),
    "html" to Color(0xFFD9896B),
    "css" to Color(0xFFA993CF),
    "sql" to Color(0xFFCFA36A),
)

/** A colour dot and the language name, the way repositories show it. */
@Composable
fun LanguageLabel(name: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(7.dp),
    ) {
        Box(
            modifier = Modifier
                .size(9.dp)
                .clip(CircleShape)
                .background(LanguageColors[name.trim().lowercase()] ?: MaterialTheme.colorScheme.outline),
        )
        Text(
            text = name,
            color = MaterialTheme.colorScheme.onSurface,
            fontFamily = DevzMono,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            maxLines = 1,
        )
    }
}

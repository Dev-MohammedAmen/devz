package com.mohamed.devz.feature.question.presentation.question_details.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp
import com.mohamed.devz.ui.theme.DevzMono

/** A tag the way developers type it: `#compose`. */
@Composable
fun TagChip(text: String) {
    Text(
        text = "#$text",
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontFamily = DevzMono,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        maxLines = 1,
    )
}

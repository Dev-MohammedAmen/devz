package com.mohamed.devz.feature.job.presentation.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.mohamed.devz.R

@Composable
fun jobTypeLabel(type: String): String = stringResource(
    when (type) {
        "part-time" -> R.string.jobtype_part_time
        "remote" -> R.string.jobtype_remote
        "contract" -> R.string.jobtype_contract
        else -> R.string.jobtype_full_time
    }
)

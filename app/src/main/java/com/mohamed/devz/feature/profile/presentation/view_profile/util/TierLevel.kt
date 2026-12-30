package com.mohamed.devz.feature.profile.presentation.view_profile.util

import androidx.annotation.StringRes
import com.mohamed.devz.R

private val TierThresholds = listOf(0, 100, 300, 600, 1000, 2000)

private val TierNames = listOf(
    R.string.gamif_tier_newcomer,
    R.string.gamif_tier_contributor,
    R.string.gamif_tier_specialist,
    R.string.gamif_tier_expert,
    R.string.gamif_tier_master,
    R.string.gamif_tier_legend,
)

val TierCount = TierThresholds.size

/** Where [points] stand on the reputation ladder. */
data class TierLevel(val points: Int) {
    val index: Int = TierThresholds.indexOfLast { points >= it }.coerceAtLeast(0)
    val isMax: Boolean = index == TierThresholds.lastIndex

    /** Progress inside the current tier, 0..1. */
    val progress: Float = if (isMax) {
        1f
    } else {
        val start = TierThresholds[index]
        ((points - start).toFloat() / (TierThresholds[index + 1] - start)).coerceIn(0f, 1f)
    }
    val pointsToNext: Int = if (isMax) 0 else TierThresholds[index + 1] - points.coerceAtLeast(0)

    @get:StringRes
    val nameRes: Int get() = TierNames[index]

    @get:StringRes
    val nextNameRes: Int? get() = TierNames.getOrNull(index + 1)
}

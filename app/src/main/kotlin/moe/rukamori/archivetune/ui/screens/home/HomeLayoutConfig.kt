package moe.rukamori.archivetune.ui.screens.home

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceIn
import androidx.compose.ui.unit.dp

object HomeLayoutConfig {
    val shelfSpacing: Dp = 16.dp
    val shelfHorizontalPadding: Dp = 32.dp

    fun cardWidth(availableWidth: Dp): Dp {
        val usableWidth = availableWidth - (shelfHorizontalPadding * 2)
        return when {
            availableWidth >= 1400.dp -> 270.dp
            availableWidth >= 1000.dp -> 235.dp
            availableWidth >= 700.dp -> 200.dp
            else -> (usableWidth / 2.35f).coerceIn(132.dp, 160.dp)
        }
    }

    fun artistSize(availableWidth: Dp): Dp =
        when {
            availableWidth >= 1000.dp -> 215.dp
            availableWidth >= 700.dp -> 185.dp
            else -> (cardWidth(availableWidth) * 0.90f).coerceIn(122.dp, 146.dp)
        }

    fun quickPicksHeroHeight(availableWidth: Dp): Dp = when {
        availableWidth >= 840.dp -> 410.dp
        availableWidth >= 600.dp -> 360.dp
        else -> 310.dp
    }

    fun heroCarouselHeight(availableWidth: Dp): Dp = when {
        availableWidth >= 840.dp -> 540.dp
        availableWidth >= 600.dp -> 470.dp
        else -> 560.dp
    }
}

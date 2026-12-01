package moe.rukamori.archivetune.ui.screens.home

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.coerceIn
import androidx.compose.ui.unit.dp

object HomeLayoutConfig {
    val shelfSpacing: Dp = 10.dp
    val shelfHorizontalPadding: Dp = 16.dp

    fun cardWidth(availableWidth: Dp): Dp {
        val usableWidth = availableWidth - (shelfHorizontalPadding * 2)
        return when {
            availableWidth >= 1400.dp -> 240.dp
            availableWidth >= 1000.dp -> 210.dp
            availableWidth >= 700.dp -> 180.dp
            else -> (usableWidth / 2.35f).coerceIn(132.dp, 160.dp)
        }
    }

    fun artistSize(availableWidth: Dp): Dp =
        when {
            availableWidth >= 1000.dp -> 190.dp
            availableWidth >= 700.dp -> 165.dp
            else -> (cardWidth(availableWidth) * 0.90f).coerceIn(122.dp, 146.dp)
        }

    fun quickPicksHeroHeight(availableWidth: Dp): Dp = when {
        availableWidth >= 840.dp -> 370.dp
        availableWidth >= 600.dp -> 345.dp
        else -> 310.dp
    }

    fun heroCarouselHeight(availableWidth: Dp): Dp = when {
        availableWidth >= 840.dp -> 500.dp
        availableWidth >= 600.dp -> 450.dp
        else -> 560.dp
    }
}

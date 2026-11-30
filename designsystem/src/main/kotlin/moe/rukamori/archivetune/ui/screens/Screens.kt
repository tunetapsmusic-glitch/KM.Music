/*
 * YumaPlayer (2026) | Modified work by MuwMix
 * ArchiveTune (2026) | Original work by © Rukamori
 * GPL-3.0 License | Contributors: see git history
 */

package moe.rukamori.archivetune.ui.screens

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import moe.rukamori.archivetune.designsystem.R

@Immutable
sealed class Screens(
    @StringRes val titleId: Int,
    @DrawableRes val iconIdInactive: Int,
    @DrawableRes val iconIdActive: Int,
    val route: String,
) {
    object Home : Screens(
        titleId = R.string.tops,
        iconIdInactive = R.drawable.ic_home_outline,
        iconIdActive = R.drawable.ic_home,
        route = "home",
    )

    object Shorts : Screens(
        titleId = R.string.shorts,
        iconIdInactive = R.drawable.ic_shorts,
        iconIdActive = R.drawable.ic_shorts,
        route = "shorts",
    )

    object Search : Screens(
        titleId = R.string.search,
        iconIdInactive = R.drawable.ic_search,
        iconIdActive = R.drawable.ic_search,
        route = "search",
    )

    object Library : Screens(
        titleId = R.string.filter_library,
        iconIdInactive = R.drawable.ic_library_outline,
        iconIdActive = R.drawable.ic_library,
        route = "library",
    )

    object MoodAndGenres : Screens(
        titleId = R.string.mood_and_genres,
        iconIdInactive = R.drawable.style,
        iconIdActive = R.drawable.style,
        route = "mood_and_genres",
    )

    companion object {
        val MainScreens = listOf(Home, Shorts, Search, Library)
        val TvMainScreens = listOf(Home, Shorts, Search, Library)
    }
}

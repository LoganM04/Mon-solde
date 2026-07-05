package com.lmcoding.monsolde.navigation

import androidx.compose.ui.graphics.vector.ImageVector
import com.lmcoding.monsolde.designsystem.AppIcons
import com.lmcoding.monsolde.feature.history.api.HistoryNavKey
import com.lmcoding.monsolde.feature.home.api.HomeNavKey
import monsolde.shared.generated.resources.Res
import monsolde.shared.generated.resources.home_title
import monsolde.shared.generated.resources.home_icon_description
import monsolde.shared.generated.resources.history_title
import monsolde.shared.generated.resources.history_icon_description
import org.jetbrains.compose.resources.StringResource

data class TopLevelNavItem(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val iconTextId: StringResource,
    val titleTextId: StringResource,
)

val HOME = TopLevelNavItem(
    selectedIcon = AppIcons.Home,
    unselectedIcon = AppIcons.Home,
    iconTextId = Res.string.home_icon_description,
    titleTextId = Res.string.home_title,
)

val HISTORY = TopLevelNavItem(
    selectedIcon = AppIcons.History,
    unselectedIcon = AppIcons.History,
    iconTextId = Res.string.history_icon_description,
    titleTextId = Res.string.history_title,
)

val TOP_LEVEL_NAV_ITEMS = mapOf(
    HomeNavKey to HOME,
    HistoryNavKey to HISTORY
)
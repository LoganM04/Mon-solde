package com.lmcoding.monsolde

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import com.lmcoding.monsolde.feature.addTransaction.api.AddTransactionNavKey
import com.lmcoding.monsolde.feature.history.api.HistoryNavKey
import com.lmcoding.monsolde.feature.home.api.HomeNavKey
import com.lmcoding.monsolde.navigation.NavigationState
import com.lmcoding.monsolde.navigation.TOP_LEVEL_NAV_ITEMS
import com.lmcoding.monsolde.navigation.rememberNavigationState
import kotlinx.coroutines.CoroutineScope
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

private val navConfig  = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(HomeNavKey::class, HomeNavKey.serializer())
            subclass(AddTransactionNavKey::class, AddTransactionNavKey.serializer())
            subclass(HistoryNavKey::class, HistoryNavKey.serializer())
        }
    }
}

@Composable
fun rememberAppState(
    coroutineScope: CoroutineScope = rememberCoroutineScope(),
) : AppState{
    val navigationState = rememberNavigationState(
        HomeNavKey,
        TOP_LEVEL_NAV_ITEMS.keys,
        config = navConfig
    )
    return remember(navigationState, coroutineScope) {
        AppState(
            navigationState = navigationState,
            coroutineScope = coroutineScope,
        )
    }

}

@Stable
class AppState(
    val navigationState: NavigationState,
    coroutineScope: CoroutineScope,
)
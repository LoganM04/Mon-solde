package com.lmcoding.monsolde.feature.home.impl.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.lmcoding.monsolde.feature.home.api.HomeNavKey
import com.lmcoding.monsolde.feature.home.impl.presentation.HomeView
import com.lmcoding.monsolde.navigation.Navigator

fun EntryProviderScope<NavKey>.homeEntry(navigator: Navigator) {
    entry<HomeNavKey> {
        HomeView(

        )
    }
}
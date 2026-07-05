package com.lmcoding.monsolde

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.lmcoding.monsolde.designsystem.AppTheme
import com.lmcoding.monsolde.feature.addTransaction.api.AddTransactionNavKey
import com.lmcoding.monsolde.feature.history.api.HistoryNavKey
import com.lmcoding.monsolde.feature.home.api.HomeNavKey
import com.lmcoding.monsolde.feature.home.impl.navigation.homeEntry
import com.lmcoding.monsolde.navigation.Navigator
import com.lmcoding.monsolde.navigation.toEntries
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic



@Composable
@Preview
fun App() {
    AppTheme {
        val appState = rememberAppState()
        App(appState)
    }
}

@Composable
internal fun App(
    appState : AppState
){
    val navigator = remember { Navigator(appState.navigationState) }

    val entryProvider = entryProvider {
        homeEntry(navigator)
    }

    NavDisplay(
        entries = appState.navigationState.toEntries(entryProvider),
        onBack = { navigator.goBack() },
    )
}
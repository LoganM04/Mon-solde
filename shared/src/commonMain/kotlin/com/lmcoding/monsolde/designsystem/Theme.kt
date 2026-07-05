package com.lmcoding.monsolde.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalProvider
import com.lmcoding.monsolde.designsystem.color.AppColorScheme
import com.lmcoding.monsolde.designsystem.color.AppExtraColors
import com.lmcoding.monsolde.designsystem.color.ExtraColorBase
import com.lmcoding.monsolde.designsystem.color.LocalAppExtraColors

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
){
    val colorScheme = AppColorScheme.fromTheme(darkTheme)
    val extraColors = AppExtraColors.fromTheme(darkTheme)

    CompositionLocalProvider(LocalAppExtraColors provides extraColors){
        MaterialTheme(
            colorScheme = colorScheme,
            typography = appTypography(),
            content = content
        )
    }
}
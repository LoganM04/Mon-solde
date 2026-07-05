package com.lmcoding.monsolde.designsystem.color

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

object AppColorScheme {
    private val light = lightColorScheme(
        primary = AmberColorBase.primaryLight,
        onPrimary = AmberColorBase.onPrimaryLight,
        primaryContainer = AmberColorBase.primaryContainerLight,
        onPrimaryContainer = AmberColorBase.onPrimaryContainerLight,
        background = Color(0xFFFFFFFF),
        surface = Color(0xFFF1EFE8),
        onSurface = Color(0xFF2C2C2A),
        onSurfaceVariant = Color(0xFF5F5E5A),
        outline = Color(0xFFD3D1C7)
    )

    private val dark = darkColorScheme(
        primary = AmberColorBase.primaryDark,
        onPrimary = AmberColorBase.onPrimaryDark,
        primaryContainer = AmberColorBase.primaryContainerDark,
        onPrimaryContainer = AmberColorBase.onPrimaryContainerDark,
        background = Color(0xFF1A1A1A),
        surface = Color(0xFF2C2C2A),
        onSurface = Color(0xFFF1EFE8),
        onSurfaceVariant = Color(0xFFB4B2A9),
        outline = Color(0xFF444441)
    )

    fun fromTheme(darkTheme: Boolean): ColorScheme {
        return if (darkTheme) dark else light
    }
}
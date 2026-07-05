package com.lmcoding.monsolde.designsystem.color

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class AppExtraColors(
    val income: Color,
    val expense: Color
){
    companion object{
        fun fromTheme(darkTheme: Boolean) : AppExtraColors = AppExtraColors(
            income = if(darkTheme) ExtraColorBase.incomeDark else ExtraColorBase.incomeLight,
            expense = if(darkTheme) ExtraColorBase.expenseDark else ExtraColorBase.expenseLight,
        )
    }
}

val LocalAppExtraColors = staticCompositionLocalOf {
    AppExtraColors(
        income = ExtraColorBase.incomeLight,
        expense = ExtraColorBase.expenseLight
    )
}
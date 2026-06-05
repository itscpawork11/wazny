package com.wazny.app.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val DarkColorScheme = darkColorScheme(
    primary = WaznyColors.GoldPrimary,
    onPrimary = WaznyColors.Midnight,
    secondary = WaznyColors.EmeraldIncome,
    background = WaznyColors.Midnight,
    surface = WaznyColors.DeepNavy,
    surfaceVariant = WaznyColors.CardDark,
    onBackground = WaznyColors.TextPrimary,
    onSurface = WaznyColors.TextPrimary,
    onSurfaceVariant = WaznyColors.TextSecondary,
    error = WaznyColors.CoralExpense
)

private val LightColorScheme = lightColorScheme(
    primary = WaznyColors.GoldPrimaryLight,
    onPrimary = WaznyColors.CreamWhite,
    secondary = WaznyColors.EmeraldIncomeLight,
    background = WaznyColors.CreamWhite,
    surface = WaznyColors.CardLight,
    surfaceVariant = WaznyColors.WarmSurface,
    onBackground = WaznyColors.TextPrimaryLight,
    onSurface = WaznyColors.TextPrimaryLight,
    onSurfaceVariant = WaznyColors.TextSecondaryLight,
    error = WaznyColors.CoralExpenseLight
)

@Composable
fun WaznyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = WaznyTypography,
            shapes = WaznyShapes,
            content = content
        )
    }
}

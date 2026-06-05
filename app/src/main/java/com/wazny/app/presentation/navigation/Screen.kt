package com.wazny.app.presentation.navigation

sealed class Screen(val route: String) {
    object Biometric : Screen("biometric")
    object Dashboard : Screen("dashboard")
    object Transactions : Screen("transactions")
    object Cards : Screen("cards")
    object Reports : Screen("reports")
    object Settings : Screen("settings")
}

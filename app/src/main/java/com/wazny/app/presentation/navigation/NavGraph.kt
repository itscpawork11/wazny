package com.wazny.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.wazny.app.presentation.screens.auth.BiometricScreen
import com.wazny.app.presentation.screens.cards.CardsScreen
import com.wazny.app.presentation.screens.dashboard.DashboardScreen
import com.wazny.app.presentation.screens.reports.ReportsScreen
import com.wazny.app.presentation.screens.settings.SettingsScreen
import com.wazny.app.presentation.screens.transactions.TransactionsScreen

@Composable
fun WaznyNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Biometric.route) {
        composable(Screen.Biometric.route) {
            BiometricScreen(onAuthenticated = {
                navController.navigate(Screen.Dashboard.route) {
                    popUpTo(Screen.Biometric.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Dashboard.route) { DashboardScreen(navController) }
        composable(Screen.Transactions.route) { TransactionsScreen(navController) }
        composable(Screen.Cards.route) { CardsScreen(navController) }
        composable(Screen.Reports.route) { ReportsScreen(navController) }
        composable(Screen.Settings.route) { SettingsScreen(navController) }
    }
}

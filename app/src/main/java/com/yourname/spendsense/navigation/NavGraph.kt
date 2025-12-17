package com.yourname.spendsense.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yourname.spendsense.ui.screens.*

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onNavigateToTransactions = { navController.navigate("transactions") },
                onNavigateToAddTransaction = { navController.navigate("add") },
                onNavigateToSettings = { navController.navigate("settings") }
            )
        }
        composable("transactions") {
            TransactionsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToAddTransaction = { navController.navigate("add") }
            )
        }
        composable("add") {
            AddTransactionScreen(
                onNavigateBack = { navController.popBackStack() },
                onTransactionAdded = { navController.popBackStack() }
            )
        }
        composable("settings") {
            SettingsScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
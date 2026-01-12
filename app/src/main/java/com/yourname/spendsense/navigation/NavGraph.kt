package com.yourname.spendsense.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.yourname.spendsense.screens.HomeScreen
import com.yourname.spendsense.screens.AddExpenseScreen
import com.yourname.spendsense.viewmodel.ExpenseViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: ExpenseViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                navController = navController,
                viewModel = viewModel
            )
        }
        composable("add_expense") {
            AddExpenseScreen(
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}
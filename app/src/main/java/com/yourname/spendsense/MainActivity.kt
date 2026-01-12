package com.yourname.spendsense

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.Composable
import com.yourname.spendsense.ui.theme.SpendSenseTheme
import com.yourname.spendsense.viewmodel.ExpenseViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpendSenseTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SpendSenseApp()
                }
            }
        }
    }
}

@Composable
fun SpendSenseApp() {
    val navController = rememberNavController()
    val viewModel: ExpenseViewModel = viewModel()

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

// Placeholder screens - replace with your actual screens
@Composable
fun HomeScreen(
    navController: androidx.navigation.NavHostController,
    viewModel: ExpenseViewModel
) {
    // Your home screen UI
}

@Composable
fun AddExpenseScreen(
    navController: androidx.navigation.NavHostController,
    viewModel: ExpenseViewModel
) {
    // Your add expense screen UI
}
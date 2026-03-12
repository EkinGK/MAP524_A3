package com.example.a3.ui.theme

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a3.viewmodel.StoreViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    // Shared ViewModel instance for all screens
    val sharedViewModel: StoreViewModel = viewModel()

    NavHost(navController = navController, startDestination = "main") {
        composable("main") { MainScreen(sharedViewModel, navController) }
        composable("manager") { ManagerScreen(navController) }
        composable("history") { HistoryScreen(sharedViewModel) }
        composable("restock") { RestockScreen(sharedViewModel) }
    }
}
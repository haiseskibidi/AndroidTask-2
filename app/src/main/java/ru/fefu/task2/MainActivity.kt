package ru.fefu.task2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.fefu.task2.ui.SplitViewModel
import ru.fefu.task2.ui.screens.*
import ru.fefu.task2.ui.theme.Task2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Task2Theme {
                val navController = rememberNavController()
                val viewModel: SplitViewModel = viewModel()
                
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("home") {
                            HomeScreen(
                                onStartClick = { navController.navigate("input") },
                                onHistoryClick = { navController.navigate("history") }
                            )
                        }
                        composable("input") {
                            InputScreen(
                                onCalculate = { total, people ->
                                    val id = viewModel.calculate(total, people)
                                    navController.navigate("result/$id")
                                }
                            )
                        }
                        composable(
                            route = "result/{calcId}",
                            arguments = listOf(navArgument("calcId") { defaultValue = "" })
                        ) { backStackEntry ->
                            val calcId = backStackEntry.arguments?.getString("calcId") ?: ""
                            val calculation = viewModel.getCalculationById(calcId)
                            ResultScreen(
                                calculation = calculation,
                                onBackToEdit = { navController.popBackStack() },
                                onNewCalculation = {
                                    viewModel.reset()
                                    navController.navigate("home") {
                                        popUpTo("home") { inclusive = true }
                                    }
                                }
                            )
                        }
                        composable("history") {
                            val history by viewModel.history.collectAsState()
                            HistoryScreen(
                                history = history,
                                onCalculationClick = { id -> navController.navigate("result/$id") },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}

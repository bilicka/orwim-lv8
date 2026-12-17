package com.example.animations

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(
    darkTheme: Boolean = false,
    onToggleTheme: () -> Unit = {}
) {
    val navController = rememberNavController()
    NavHost(
            navController = navController,
            startDestination = "list",
            // 6: Implementirati tranziciju unaprijed i unazad prilikom promjene zaslona.
            // it je sirina zaslona, a predznak odreduje smjer pomaka
            // slideIn: it = ulazi s desne strane, -it = ulazi s lijeve strane
            // slideOut: it = izlazi udesno, -it = izlazi ulijevo
            enterTransition = { slideInHorizontally { it } },
            exitTransition = { slideOutHorizontally { -it } },
            popEnterTransition = { slideInHorizontally { -it } },
            popExitTransition = { slideOutHorizontally { it } }
        ){
        composable("list") {
            TaskListScreen(
                onTaskClick = { task -> navController.navigate("details/${task.id}") },
                darkTheme = darkTheme,
                onToggleTheme = onToggleTheme
            )
        }
        composable("details/{taskId}") { entry ->
            val id = entry.arguments?.getString("taskId")?.toIntOrNull()
            val task = allTasks.firstOrNull { it.id == id }

            if (task != null) {
                TaskDetailsScreen(task = task, onBack = { navController.popBackStack() })
            }
        }
    }
}

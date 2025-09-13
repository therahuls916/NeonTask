// FileName: AppNavigation.kt
package com.rahul.auric.neontask.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rahul.auric.neontask.NeonTasksApplication
import com.rahul.auric.neontask.ui.screens.AddEditTaskScreen
import com.rahul.auric.neontask.ui.screens.HomeScreen
import com.rahul.auric.neontask.ui.screens.TaskViewModel
import com.rahul.auric.neontask.ui.screens.TaskViewModelFactory

// Define navigation routes
object AppRoute {
    const val HOME = "home"
    const val TASK_DETAIL = "task_detail"
    const val TASK_ID_ARG = "taskId"
    // The full route for editing is "task_detail/{taskId}"
    // The route for adding is "task_detail/-1"
    val taskDetailRoute = "$TASK_DETAIL/{$TASK_ID_ARG}"
}

@Composable
fun AppNavigation(app: NeonTasksApplication) {
    val navController = rememberNavController()
    // Create a single ViewModel instance to be shared by both screens
    val taskViewModel: TaskViewModel = viewModel(
        factory = TaskViewModelFactory(app.repository)
    )

    NavHost(
        navController = navController,
        startDestination = AppRoute.HOME
    ) {
        // Home Screen
        composable(route = AppRoute.HOME) {
            HomeScreen(
                viewModel = taskViewModel,
                onAddTaskClicked = {
                    // Navigate with -1 to indicate a new task
                    navController.navigate("${AppRoute.TASK_DETAIL}/-1")
                },
                onEditTaskClicked = { taskId ->
                    // Navigate with the actual task ID for editing
                    navController.navigate("${AppRoute.TASK_DETAIL}/$taskId")
                }
            )
        }

        // Add/Edit Task Screen
        composable(
            route = AppRoute.taskDetailRoute,
            arguments = listOf(navArgument(AppRoute.TASK_ID_ARG) { type = NavType.IntType })
        ) { backStackEntry ->
            // Extract the taskId from the route
            val taskId = backStackEntry.arguments?.getInt(AppRoute.TASK_ID_ARG) ?: -1
            AddEditTaskScreen(
                onNavigateBack = { navController.popBackStack() },
                viewModel = taskViewModel,
                taskId = taskId
            )
        }
    }
}
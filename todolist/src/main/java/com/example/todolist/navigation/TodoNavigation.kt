package com.example.todolist.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen

@Composable
fun TodoNavigation(todos: List<TodoItem>, onToggle: (Int) -> Unit) {
    val navController = rememberNavController()
    Surface(Modifier.fillMaxSize()) {
        NavHost(navController, "List", modifier = Modifier.safeDrawingPadding()) {
            composable("List") {
                TodoListScreen(todos, { id -> navController.navigate("Detail/" + id) }, onToggle)
            }
            composable(
                route = "Detail/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { entry ->
                val id = entry.arguments?.getInt("id")
                TodoDetailScreen(todos.find { it.id == id }) { navController.popBackStack() }
            }
        }
    }
}

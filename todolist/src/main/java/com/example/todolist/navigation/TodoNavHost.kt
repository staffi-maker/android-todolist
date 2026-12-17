package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.screen.*

@Composable
fun TodoNavHost(items: List<TodoItem>, toggle: (Int) -> Unit) {
    val controller = rememberNavController()
    NavHost(navController = controller, startDestination = "List") {
        composable("List") {
            TodoListScreen(items, open = { id -> controller.navigate("Detail/$id") }, toggle = toggle)
        }
        composable("Detail/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) {
            val id = it.arguments?.getInt("id")
            TodoDetailScreen(items.find { task -> task.id == id }) { controller.popBackStack() }
        }
    }
}

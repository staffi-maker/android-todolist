package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.example.todolist.presentation.ui.component.TodoCard

@Composable
fun TodoListScreen(tasks: List<TodoItem>, open: (Int) -> Unit, toggle: (Int) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Мои задачи", style = MaterialTheme.typography.headlineMedium)
            Text("Выполнено: ${tasks.count { it.isCompleted }} из ${tasks.size}",
                color = MaterialTheme.colorScheme.primary)
        }
        items(tasks, key = { it.id }) { task ->
            TodoCard(task, open = { open(task.id) }, toggle = { toggle(task.id) })
        }
    }
}

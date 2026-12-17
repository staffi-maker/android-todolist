package com.example.todolist.presentation.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

@Composable
fun TodoCard(item: TodoItem, open: () -> Unit, toggle: () -> Unit) {
    Card(onClick = open, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = item.isCompleted, onCheckedChange = { toggle() },
                modifier = Modifier.testTag("check-${item.id}").semantics {
                    contentDescription = "Выполнено: ${item.title}"
                }
            )
            Column(Modifier.padding(start = 8.dp)) {
                Text(item.title, style = MaterialTheme.typography.titleMedium)
                Text(item.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

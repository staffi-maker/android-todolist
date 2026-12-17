package com.example.todolist.data.repository

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(private val load: () -> List<TodoItemDto>) : TodoRepository {
    // Файл задаёт начальные значения. Дальше изменяется только локальная копия.
    private var cache: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        cache?.let { return it }
        val items = withContext(Dispatchers.IO) {
            load().map { TodoItem(it.id, it.title, it.description, it.isCompleted) }
        }
        cache = items
        return items
    }

    override suspend fun toggleTodo(id: Int) {
        cache = getTodos().map {
            if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it
        }
    }
}

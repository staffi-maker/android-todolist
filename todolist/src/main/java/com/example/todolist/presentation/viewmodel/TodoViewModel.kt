package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class TodoState(
    val items: List<TodoItem> = emptyList(),
    val loading: Boolean = true,
    val failed: Boolean = false
)

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val current = MutableStateFlow(TodoState())
    val state = current.asStateFlow()

    init { refresh() }

    fun refresh() {
        current.value = TodoState()
        viewModelScope.launch {
            try {
                current.value = TodoState(getTodos(), loading = false)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                current.value = TodoState(loading = false, failed = true)
            }
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            current.value = TodoState(getTodos(), loading = false)
        }
    }
}

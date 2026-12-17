package com.example.todolist

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.*
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

class TodoUseCaseTest {
    private val repository = TodoRepositoryImpl {
        (1..3).map { TodoItemDto(it, "Задача $it", "Описание", it == 2) }
    }
    private val get = GetTodosUseCase(repository)
    private val toggle = ToggleTodoUseCase(repository)

    @Test fun getTodosReturnsThreeTasks() = runTest {
        assertEquals(3, get().size)
        assertEquals(listOf(1, 2, 3), get().map { it.id })
    }

    @Test fun toggleChangesOnlySelectedTask() = runTest {
        val before = get()
        toggle(1)
        val after = get()
        assertTrue(after[0].isCompleted)
        assertEquals(before.drop(1), after.drop(1))
        toggle(1)
        assertEquals(before, get())
    }
}

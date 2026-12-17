package com.example.todolist.data.local

import android.content.Context
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TodoJsonDataSource(private val context: Context) {
    fun getTodos(): List<TodoItemDto> =
        context.assets.open("todos.json").bufferedReader().use { reader ->
            val type = object : TypeToken<List<TodoItemDto>>() {}.type
            Gson().fromJson(reader, type)
        }
}

package com.example.todolist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.*
import com.example.todolist.navigation.TodoNavHost
import com.example.todolist.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    private val model by viewModels<TodoViewModel> {
        viewModelFactory {
            initializer {
                val source = TodoJsonDataSource(applicationContext)
                val repository = TodoRepositoryImpl(source::getTodos)
                TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF485D98))) {
                val state by model.state.collectAsStateWithLifecycle()
                Surface(Modifier.fillMaxSize()) {
                    Box(Modifier.safeDrawingPadding(), contentAlignment = Alignment.Center) {
                        when {
                            state.loading -> CircularProgressIndicator()
                            state.failed -> Button(onClick = model::refresh) { Text("Повторить загрузку") }
                            else -> TodoNavHost(state.items, model::toggle)
                        }
                    }
                }
            }
        }
    }
}

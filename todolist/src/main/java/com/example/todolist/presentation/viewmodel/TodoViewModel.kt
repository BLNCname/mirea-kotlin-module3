package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface TodoState {
    data object Loading : TodoState
    data class Content(val todos: List<TodoItem>) : TodoState
    data object LoadFailed : TodoState
}

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<TodoState>(TodoState.Loading)
    val state = _state.asStateFlow()

    init {
        reload()
    }

    fun reload() {
        _state.value = TodoState.Loading
        viewModelScope.launch {
            try {
                _state.value = TodoState.Content(getTodos())
            } catch (_: IOException) {
                _state.value = TodoState.LoadFailed
            }
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            _state.value = TodoState.Content(getTodos())
        }
    }
}

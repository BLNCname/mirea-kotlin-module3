package com.example.todolist.data.repository

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class TodoRepositoryImpl(
    private val readTodos: suspend () -> List<TodoItemDto>
) : TodoRepository {
    private val mutex = Mutex()
    private var todos: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        getOrLoadTodos()
    }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            todos = getOrLoadTodos().map { todo ->
                if (todo.id == id) todo.copy(isCompleted = !todo.isCompleted) else todo
            }
        }
    }

    private suspend fun getOrLoadTodos(): List<TodoItem> {
        val current = todos
        if (current != null) return current

        val loaded = readTodos().map { it.toDomain() }
        todos = loaded
        return loaded
    }
}

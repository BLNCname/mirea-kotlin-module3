package com.example.todolist

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoUseCasesTest {
    private val repository = TodoRepositoryImpl {
        listOf(
            TodoItemDto(1, "Купить молоко", "2 литра", false),
            TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItemDto(3, "Сделать ДЗ по Android", "Compose", false)
        )
    }
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun getTodosReturnsThreeTasks() = runBlocking {
        assertEquals(listOf(1, 2, 3), getTodos().map { it.id })
    }

    @Test
    fun toggleTodoChangesCompletion() = runBlocking {
        assertFalse(getTodos().first().isCompleted)
        toggleTodo(1)
        assertTrue(getTodos().first().isCompleted)
        assertTrue(getTodos()[1].isCompleted)
        toggleTodo(1)
        assertFalse(getTodos().first().isCompleted)
    }
}

package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.TodoRow

@Composable
fun TodoListScreen(
    todos: List<TodoItem>,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text("Список задач", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Выполнено " + todos.count { it.isCompleted } + " из " + todos.size,
            style = MaterialTheme.typography.bodyMedium
        )
        LazyColumn(
            modifier = Modifier.weight(1f).padding(top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(todos, key = { it.id }) { todo ->
                TodoRow(todo, onOpen = { onOpen(todo.id) }, onToggle = { onToggle(todo.id) })
            }
        }
    }
}

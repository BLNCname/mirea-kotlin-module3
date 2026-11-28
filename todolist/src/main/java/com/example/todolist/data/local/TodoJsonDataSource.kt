package com.example.todolist.data.local

import android.content.Context
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.JsonParseException
import com.google.gson.reflect.TypeToken
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoJsonDataSource(context: Context) {
    private val assets = context.applicationContext.assets
    private val type = object : TypeToken<List<TodoItemDto>>() {}.type
    private val gson = Gson()

    suspend fun getTodos(): List<TodoItemDto> = withContext(Dispatchers.IO) {
        try {
            assets.open("todos.json").bufferedReader().use { reader ->
                gson.fromJson<List<TodoItemDto>>(reader, type)
                    ?: throw IOException("В todos.json отсутствует список")
            }
        } catch (error: JsonParseException) {
            throw IOException("Не удалось разобрать todos.json", error)
        }
    }
}

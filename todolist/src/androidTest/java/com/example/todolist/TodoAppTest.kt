package com.example.todolist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoAppTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun showsAllThreeTasksFromJson() {
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
        compose.onNodeWithText("Позвонить маме").assertIsDisplayed()
        compose.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxTogglesCompletion() {
        val checkbox = compose.onNodeWithTag("todo-check-1")
        checkbox.assertIsOff()
        checkbox.performClick()
        checkbox.assertIsOn()
        checkbox.performClick()
        checkbox.assertIsOff()
    }

    @Test
    fun opensDetailAndReturnsToList() {
        compose.onNodeWithText("Купить молоко").performClick()
        compose.onNodeWithText("Назад").assertIsDisplayed()
        compose.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        compose.onNodeWithText("Не выполнено").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Список задач").assertIsDisplayed()
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
    }
}

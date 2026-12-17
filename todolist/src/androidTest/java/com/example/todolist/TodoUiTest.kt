package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TodoUiTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    private fun awaitList() {
        ui.waitUntil(10_000) {
            ui.onAllNodesWithText("Мои задачи").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test fun threeItemsFromJsonAreVisible() {
        awaitList()
        listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android").forEach {
            ui.onNodeWithText(it).assertIsDisplayed()
        }
        ui.onAllNodes(isToggleable()).assertCountEquals(3)
        ui.onNodeWithTag("check-2").assertIsOn()
    }

    @Test fun checkboxUpdatesListAndDetail() {
        awaitList()
        ui.onNodeWithTag("check-1").assertIsOff().performClick().assertIsOn()
        ui.onNodeWithText("Выполнено: 2 из 3").assertIsDisplayed()
        ui.onNodeWithText("Купить молоко").performClick()
        ui.onNodeWithText("Выполнено").assertIsDisplayed()
        ui.onNodeWithText("Назад").performClick()
        ui.onNodeWithTag("check-1").assertIsOn().performClick().assertIsOff()
    }

    @Test fun listToDetailAndBack() {
        awaitList()
        ui.onNodeWithText("Купить молоко").performClick()
        ui.onNodeWithText("Купить молоко").assertIsDisplayed()
        ui.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        ui.onNodeWithText("Не выполнено").assertIsDisplayed()
        ui.onNodeWithText("Назад").performClick()
        ui.onNodeWithText("Мои задачи").assertIsDisplayed()
        ui.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}

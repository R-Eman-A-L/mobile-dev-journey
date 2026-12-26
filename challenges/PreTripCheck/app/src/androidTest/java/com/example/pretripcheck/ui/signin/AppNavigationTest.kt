package com.example.pretripcheck.ui.signin

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.espresso.Espresso
import com.example.pretripcheck.ui.AppNavigation
import com.example.pretripcheck.ui.ChecklistKey
import org.junit.Rule
import org.junit.Test

class AppNavigationTest {
    @get:Rule
    val composeTestRule = createComposeRule()


    @Test
    fun myInspections_showsInspections() {
        composeTestRule.setContent { AppNavigation(startKey = ChecklistKey) }

        composeTestRule.onNodeWithText("My inspections").performClick()

        composeTestRule.onNodeWithText("My inspections").assertIsDisplayed()
        composeTestRule.onNodeWithText("Sign out").assertDoesNotExist()
    }

    @Test
    fun back_fromInspections_returnsToChecklist() {
        composeTestRule.setContent { AppNavigation(startKey = ChecklistKey) }

        composeTestRule.onNodeWithText("My inspections").performClick()

        Espresso.pressBack()

        composeTestRule.onNodeWithText("Checklist").assertIsDisplayed()

    }
}
package com.example.pretripcheck.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.espresso.Espresso
import org.junit.Rule
import org.junit.Test

class AppNavigationTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun fakeSignIn_showsChecklist_andRemovesSignIn() {
        composeTestRule.setContent { AppNavigation() }

        composeTestRule.onNodeWithText("Fake sign in").performClick()
        composeTestRule.onNodeWithText("Checklist").assertIsDisplayed()
        composeTestRule.onNodeWithText("Sign in").assertDoesNotExist() // Sign in is no longer on screen (the back stack itself is checked by hand: Back closes the app)
    }

    @Test
    fun myInspections_showsInspections() {
        composeTestRule.setContent { AppNavigation() }

        composeTestRule.onNodeWithText("Fake sign in").performClick()
        composeTestRule.onNodeWithText("My inspections").performClick()

        composeTestRule.onNodeWithText("My inspections").assertIsDisplayed()
        composeTestRule.onNodeWithText("Sign out").assertDoesNotExist()
    }

    @Test
    fun back_fromInspections_returnsToChecklist() {
        composeTestRule.setContent { AppNavigation() }

        composeTestRule.onNodeWithText("Fake sign in").performClick()
        composeTestRule.onNodeWithText("My inspections").performClick()

        Espresso.pressBack()

        composeTestRule.onNodeWithText("Checklist").assertIsDisplayed()

    }

    @Test
    fun signOut_showsSignIn_andRemovesChecklist() {
        composeTestRule.setContent { AppNavigation() }

        composeTestRule.onNodeWithText("Fake sign in").performClick()
        composeTestRule.onNodeWithText("Sign out").performClick()

        composeTestRule.onNodeWithText("Sign in").assertIsDisplayed()
        composeTestRule.onNodeWithText("Checklist").assertDoesNotExist()
    }
}
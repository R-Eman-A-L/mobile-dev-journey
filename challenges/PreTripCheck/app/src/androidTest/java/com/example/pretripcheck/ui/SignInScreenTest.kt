package com.example.pretripcheck.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import com.example.pretripcheck.ui.signin.SignInScreen
import com.example.pretripcheck.ui.signin.SignInUiState
import org.junit.Rule
import org.junit.Assert.assertEquals
import org.junit.Test

class SignInScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loadingState_disableCreateAccount_andHidesSignInText() {
        composeTestRule.setContent {
            SignInScreen(
                state = SignInUiState(isLoading = true),
                onEmailChanged = {},
                onPasswordChanged = {},
                onSignIn = {},
                onSignUp = {})
        }

        composeTestRule.onNodeWithText("Create account").assertIsNotEnabled()
        composeTestRule.onNodeWithText("Sign in").assertDoesNotExist()
    }

    @Test
    fun errorState_showsTheMessage() {
        composeTestRule.setContent {
            SignInScreen(
                state = SignInUiState(errorMessage = "Enter a valid email"),
                onEmailChanged = {},
                onPasswordChanged = {},
                onSignIn = {},
                onSignUp = {})
        }

        composeTestRule.onNodeWithText("Enter a valid email").assertIsDisplayed()
    }

    @Test
    fun typingEmail_sendsTextOnEmailChanged() {
        var typed = ""

        composeTestRule.setContent {
            SignInScreen(
                state = SignInUiState(),
                onEmailChanged = { typed = it },
                onPasswordChanged = {},
                onSignIn = {},
                onSignUp = {}
            )
        }
        composeTestRule.onNodeWithText("Email").performTextInput("emma@test.com")
        assertEquals("emma@test.com", typed)
    }


    @Test
    fun typingEmail_withOperator_showsText() {
        var state by mutableStateOf(SignInUiState())          // a box the test can change

        composeTestRule.setContent {
            SignInScreen(
                state = state,                                 // the screen reads this box
                onEmailChanged = {
                    state = state.copy(email = it)
                },   // the operator: updates the box
                onPasswordChanged = {}, onSignIn = {}, onSignUp = {},
            )
        }
        composeTestRule.onNodeWithText("Email").performTextInput("emma@test.com")
        composeTestRule.onNodeWithText("emma@test.com").assertIsDisplayed()
    }
}
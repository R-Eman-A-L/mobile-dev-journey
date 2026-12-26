package com.example.pretripcheck.ui.signin

import com.example.pretripcheck.MainDispatcherRule
import com.example.pretripcheck.data.FakeAuthRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SignInViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()


    @Test
    fun badEmail_showMessage_andNobodySignIn() = runTest {
        val fake = FakeAuthRepository()
        val viewModel = SignInViewModel(fake)

        viewModel.onEmailChanged("emma@")
        viewModel.onPasswordChanged("abc123")
        viewModel.onSignIn()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("Enter a valid email", state.errorMessage)
        assertFalse(state.isSignedIn)
        assertNull(fake.currentUser())

    }

    @Test
    fun wrongPassword_showsMessage_andNobodySignIn() = runTest {
        val fake = FakeAuthRepository()
        fake.signUp("eman@test.com", "abc123")
        fake.signOut()
        val viewModel = SignInViewModel(fake)

        viewModel.onEmailChanged("eman@test.com")
        viewModel.onPasswordChanged("wrong1")
        viewModel.onSignIn()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals("Email or password is incorrect", state.errorMessage)
        assertFalse(state.isLoading)
        assertFalse(state.isSignedIn)

    }

    @Test
    fun rightEmail_rightPassword_successfulSignIn() = runTest {
        val fake = FakeAuthRepository()
        fake.signUp("eman@test.com", "abc123")
        fake.signOut()
        val viewModel = SignInViewModel(fake)

        viewModel.onEmailChanged("eman@test.com")
        viewModel.onPasswordChanged("abc123")
        viewModel.onSignIn()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state.isSignedIn)
        assertFalse(state.isLoading)
        assertNull(state.errorMessage)
    }

    @Test
    fun signUp_existingEmail_showsMessage() = runTest {
        val fake = FakeAuthRepository()
        fake.signUp("emma@test.com", "abc123")
        fake.signOut()
        val viewModel = SignInViewModel(fake)

        viewModel.onEmailChanged("emma@test.com")
        viewModel.onPasswordChanged("abc123")
        viewModel.onSignUp()
        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertEquals("An account already exists with this email", state.errorMessage)
        assertFalse(state.isLoading)
        assertFalse(state.isSignedIn)
    }
}

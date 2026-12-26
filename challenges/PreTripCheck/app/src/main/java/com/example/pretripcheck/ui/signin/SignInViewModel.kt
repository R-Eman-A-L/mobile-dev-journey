package com.example.pretripcheck.ui.signin

import androidx.core.util.PatternsCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pretripcheck.data.AuthError
import com.example.pretripcheck.data.AuthException
import com.example.pretripcheck.data.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(SignInUiState(isSignedIn = authRepository.currentUser() != null))
    val uiState: StateFlow<SignInUiState> = _uiState.asStateFlow()

    fun onSignIn() = onSubmit(false)

    fun onSignUp() = onSubmit(true)

    fun onEmailChanged(text: String) {
        _uiState.update {
            it.copy(
                email = text,
                errorMessage = null
            )
        }
    }

    fun onPasswordChanged(text: String) {
        _uiState.update {
            it.copy(
                password = text,
                errorMessage = null
            )
        }
    }


    private fun onSubmit(createAccount: Boolean) {
        val state = _uiState.value
        if (state.isLoading) return

        val email = state.email.trim()

        val problem = validate(email, state.password)

        if (problem != null) {
            _uiState.update { it.copy(errorMessage = problem) }
            return
        }
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            try {
                if (createAccount) {
                    authRepository.signUp(email = email, password = state.password)
                } else {
                    authRepository.signIn(email = email, password = state.password)
                }

                _uiState.update { it.copy(isSignedIn = true, isLoading = false) }

            } catch (e: AuthException) {
                _uiState.update { it.copy(isLoading = false, errorMessage = messageFor(e.error)) }

            }
        }
    }

    private fun validate(email: String, password: String): String? {
        if (email.isEmpty()) return "Enter your email"

        if (!PatternsCompat.EMAIL_ADDRESS.matcher(email).matches()) return "Enter a valid email"

        if (password.isEmpty()) return "Enter your password"

        return null
    }

    private fun messageFor(error: AuthError): String = when (error) {
        AuthError.WrongCredentials -> "Email or password is incorrect"
        AuthError.WeakPassword -> "Password is too weak"
        AuthError.EmailAlreadyUsed -> "An account already exists with this email"
        AuthError.NoInternet -> "No internet connection"
        AuthError.Unknown -> "Something went wrong. Try again"
    }
}

package com.example.pretripcheck.ui.signin

data class SignInUiState(
    val email: String = "",
    val password: String = "",
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
    val isSignedIn: Boolean = false,
)
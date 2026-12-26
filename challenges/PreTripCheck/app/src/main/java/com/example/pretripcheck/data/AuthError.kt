package com.example.pretripcheck.data

sealed interface AuthError {
    data object WrongCredentials : AuthError
    data object EmailAlreadyUsed : AuthError
    data object WeakPassword : AuthError
    data object NoInternet : AuthError
    data object Unknown : AuthError
}

class AuthException(val error: AuthError) : Exception()
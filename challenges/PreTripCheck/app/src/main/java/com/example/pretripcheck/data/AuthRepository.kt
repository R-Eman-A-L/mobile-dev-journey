package com.example.pretripcheck.data

interface AuthRepository {
    fun currentUser(): User?
    suspend fun signIn(email: String, password: String): User
    suspend fun signUp(email: String, password: String): User
    fun signOut()
}
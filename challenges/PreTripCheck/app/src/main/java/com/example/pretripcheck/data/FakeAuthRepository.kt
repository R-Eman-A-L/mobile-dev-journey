package com.example.pretripcheck.data

class FakeAuthRepository: AuthRepository {
    private val accounts = mutableMapOf<String, String>()
    private var signedIn: User? = null
    private var nextId = 1
    private val users = mutableMapOf<String, User>()
    var failWith: AuthError? = null

    override fun currentUser(): User? = signedIn

    override suspend fun signIn(
        email: String,
        password: String
    ): User {
        failWith?.let { throw AuthException(it) }

        if (!accounts.contains(email) || accounts[email] != password){
            throw AuthException(AuthError.WrongCredentials)
        }

        val user = users.getValue(email)
        signedIn = user

        return user
    }

    override suspend fun signUp(
        email: String,
        password: String
    ): User {
        failWith?.let { throw AuthException(it) }

        if (password.length < 6) throw AuthException(AuthError.WeakPassword)
        if (accounts.contains(email)) throw AuthException(AuthError.EmailAlreadyUsed)

        val user = User(id = "user-$nextId", email = email)
        nextId++
        users[email] = user
        accounts[email] = password
        signedIn = user

        return user
    }

    override fun signOut() {
        signedIn = null
    }
}
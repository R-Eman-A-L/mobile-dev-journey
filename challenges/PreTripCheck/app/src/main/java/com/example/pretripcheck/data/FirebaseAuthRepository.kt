package com.example.pretripcheck.data

import com.google.firebase.FirebaseException
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FirebaseAuthRepository @Inject constructor(
    private val auth: FirebaseAuth
) : AuthRepository {
    override fun currentUser(): User? = auth.currentUser?.let { User(it.uid, it.email) }

    override suspend fun signIn(
        email: String,
        password: String
    ): User {
        try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user ?: throw AuthException(AuthError.Unknown)
            return User(firebaseUser.uid, firebaseUser.email)
        } catch (e: FirebaseAuthWeakPasswordException) {
            throw AuthException(AuthError.WeakPassword)
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            throw AuthException(AuthError.WrongCredentials)
        } catch (e: FirebaseAuthUserCollisionException) {
            throw AuthException(AuthError.EmailAlreadyUsed)
        } catch (e: FirebaseNetworkException) {
            throw AuthException(AuthError.NoInternet)
        } catch (e: FirebaseException) {
            throw AuthException(AuthError.Unknown)
        }
    }

    override suspend fun signUp(
        email: String,
        password: String
    ): User {
        try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user ?: throw AuthException(AuthError.Unknown)
            return User(firebaseUser.uid, firebaseUser.email)
        } catch (e: FirebaseAuthWeakPasswordException) {
            throw AuthException(AuthError.WeakPassword)
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            throw AuthException(AuthError.WrongCredentials)
        } catch (e: FirebaseAuthUserCollisionException) {
            throw AuthException(AuthError.EmailAlreadyUsed)
        } catch (e: FirebaseNetworkException) {
            throw AuthException(AuthError.NoInternet)
        } catch (e: FirebaseException) {
            throw AuthException(AuthError.Unknown)
        }
    }

    override fun signOut() = auth.signOut()


}
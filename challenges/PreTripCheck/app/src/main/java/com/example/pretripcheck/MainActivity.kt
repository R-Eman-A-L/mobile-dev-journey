package com.example.pretripcheck

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.pretripcheck.data.AuthRepository
import com.example.pretripcheck.ui.AppNavigation
import com.example.pretripcheck.ui.ChecklistKey
import com.example.pretripcheck.ui.SignInKey
import com.example.pretripcheck.ui.theme.PreTripCheckTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var authRepository: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val startKey = if (authRepository.currentUser() != null) ChecklistKey else SignInKey
        setContent {
            PreTripCheckTheme {
                AppNavigation(startKey = startKey)
            }
        }
    }
}
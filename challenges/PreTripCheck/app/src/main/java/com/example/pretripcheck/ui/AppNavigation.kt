package com.example.pretripcheck.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(SignInKey)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<SignInKey> {
                Placeholder("Sign in") {
                    Button(onClick = {
                        backStack.add(ChecklistKey)
                        backStack.removeAll { it != ChecklistKey }
                    }) {
                        Text("Fake sign in")
                    }
                }
            }

            entry<ChecklistKey> {
                Placeholder("Checklist") {
                    Button(onClick = {
                        backStack.add(InspectionsKey)
                    }) {
                        Text("My inspections")
                    }

                    Button(onClick = {
                        backStack.add(SignInKey)
                        backStack.removeAll { it != SignInKey }
                    }) {
                        Text("Sign out")
                    }
                }
            }

            entry<InspectionsKey> {
                Placeholder("My inspections") {

                }
            }
        }
    )
}

@Composable
private fun Placeholder(title: String, buttons: @Composable () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Text(title)
        buttons()
    }
}
package com.example.mybookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.mybookshelf.data.repository.LocalBooksRepository
import com.example.mybookshelf.navigation.Routes.*
import com.example.mybookshelf.screens.addedit.AddEditScreen
import com.example.mybookshelf.screens.home.HomeScreen
import com.example.mybookshelf.screens.home.HomeViewModel
import com.example.mybookshelf.screens.login.LoginScreen
import com.example.mybookshelf.screens.login.LoginViewModel

@Composable
fun NavigationWrapper() {
    val backStack =  rememberNavBackStack(Home("Paco"))

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider =
            entryProvider {
                entry<Login> {
                    LoginScreen(
                        loginViewModel = LoginViewModel(),
                        doLogin = {
                            backStack.add(Home(user = it))
                        }
                    )
                }
                entry<Home> { key ->
                    HomeScreen(
                        name = key.user,
                        onBack = { backStack.removeAt(backStack.lastIndex) },
                        goToAddScreen = { backStack.add(AddEdit) },
                        goToEditScreen = { backStack.add(AddEdit) },
                        homeViewModel = HomeViewModel(
                            repository = LocalBooksRepository()
                        )
                    )
                }
                entry<AddEdit> {
                    AddEditScreen()
                }
        }
    )
}




package com.example.mybookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.mybookshelf.screens.login.LoginScreen
import com.example.mybookshelf.screens.login.LoginViewModel
import com.example.mybookshelf.screens.home.HomeScreen
import com.example.mybookshelf.ui.theme.MyBookShelfTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyBookShelfTheme {

                var userName by rememberSaveable {
                    mutableStateOf<String?>(null)
                }

                val loginViewModel = remember {
                    LoginViewModel()
                }

                if (userName == null) {
                    LoginScreen(
                        loginViewModel = loginViewModel,
                        doLogin = { userName = it }
                    )
                } else {
                    HomeScreen(
                        userName = userName ?: "",
                        onBack = { userName = null }
                    )
                }
            }
        }
    }
}



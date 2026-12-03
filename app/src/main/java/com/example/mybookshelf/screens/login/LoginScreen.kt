package com.example.mybookshelf.screens.login

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybookshelf.R

// Colores del proyecto
private val rosa = Color(0xFFF8BBD0)
private val crema = Color(0xFFFFF8F0)
private val marron = Color(0xFF5D4037)

// Pantalla principal del login
@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel,
    doLogin: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(crema)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Logo()

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "MyBookshelf",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = marron
            )

            Spacer(modifier = Modifier.height(30.dp))

            LoginBody(
                doLogin = doLogin,
                loginViewModel = loginViewModel
            )
        }
    }
}

// Logo de MyBookshelf
@Composable
fun Logo() {
    Image(
        painter = painterResource(
            R.drawable.logo_mybookshelf
        ),
        contentDescription = "Logo MyBookshelf",
        modifier = Modifier.size(130.dp)
    )
}

// Contenido del login
@Composable
fun LoginBody(
    doLogin: (String) -> Unit,
    loginViewModel: LoginViewModel
) {
    val context = LocalContext.current

    val userName by loginViewModel.userName.observeAsState("")
    val password by loginViewModel.password.observeAsState("")

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        UserName(
            userName = userName,
            onChange = {
                loginViewModel.onLoginChange(it, password)
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Password(
            password = password,
            onChange = {
                loginViewModel.onLoginChange(userName, it)
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Botones en la misma fila
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(modifier = Modifier.weight(1f)) {
                LoginButton(
                    userName = userName,
                    doLogin = doLogin
                )
            }

            Box(modifier = Modifier.weight(1f)) {
                RegisterButton()
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        HorizontalDivider(color = rosa)

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "O inicia sesión con",
            fontSize = 14.sp,
            color = marron
        )

        Spacer(modifier = Modifier.height(15.dp))

        SocialLogin()
    }
}

// Campo de usuario
@Composable
fun UserName(
    userName: String,
    onChange: (String) -> Unit
) {
    TextField(
        value = userName,
        onValueChange = onChange,
        label = { Text("Usuario") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

// Campo de contraseña
@Composable
fun Password(
    password: String,
    onChange: (String) -> Unit
) {
    var passVisibility by rememberSaveable {
        mutableStateOf(false)
    }

    TextField(
        value = password,
        onValueChange = onChange,
        label = { Text("Contraseña") },
        singleLine = true,
        visualTransformation = if (passVisibility) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        trailingIcon = {
            TextButton(
                onClick = {
                    passVisibility = !passVisibility
                }
            ) {
                Text(
                    text = if (passVisibility) "Ocultar" else "Ver",
                    color = marron
                )
            }
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

// Botón iniciar sesión
@Composable
fun LoginButton(
    userName: String,
    doLogin: (String) -> Unit
) {
    Button(
        onClick = {
            doLogin(userName)
        },
        enabled = true,
        colors = ButtonDefaults.buttonColors(
            containerColor = rosa,
            contentColor = marron
        ),
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(
            horizontal = 8.dp,
            vertical = 10.dp
        )
    ) {
        Text(
            text = "Iniciar sesión",
            maxLines = 1,
            fontSize = 13.sp
        )
    }
}

// Botón registrarse
@Composable
fun RegisterButton() {
    val context = LocalContext.current

    Button(
        onClick = {
            Toast.makeText(
                context,
                "No implementado",
                Toast.LENGTH_SHORT
            ).show()
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = rosa,
            contentColor = marron
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Registrarse")
    }
}

// Botones Google y Facebook
@Composable
fun SocialLogin() {
    val context = LocalContext.current

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Button(
            onClick = {
                Toast.makeText(
                    context,
                    "No implementado",
                    Toast.LENGTH_SHORT
                ).show()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = rosa,
                contentColor = marron
            ),
            modifier = Modifier.weight(1f)
        ) {
            Text("Google")
        }

        Button(
            onClick = {
                Toast.makeText(
                    context,
                    "No implementado",
                    Toast.LENGTH_SHORT
                ).show()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = rosa,
                contentColor = marron
            ),
            modifier = Modifier.weight(1f)
        ) {
            Text("Facebook")
        }
    }
}

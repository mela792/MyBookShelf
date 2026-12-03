package com.example.mybookshelf.screens.home

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

@Composable
fun HomeScreen(
    userName: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    val crema = Color(0xFFFFF8F0)
    val marron = Color(0xFF5D4037)

    Scaffold(
        containerColor = crema,

        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = {
                        (context as? Activity)?.finishAffinity()
                    }

                ) {
                    Text(
                        text = "✕",
                        color = marron,
                        fontSize = 26.sp
                    )
                }
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Bienvenid@ a MyBookShelf",
                color = marron,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

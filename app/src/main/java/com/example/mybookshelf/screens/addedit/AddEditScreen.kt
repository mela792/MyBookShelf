package com.example.mybookshelf.screens.addedit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybookshelf.domain.model.Book
import com.example.mybookshelf.ui.theme.Main
import com.example.mybookshelf.ui.theme.Secondary

@Composable
fun AddEditScreen(addEditViewModel: AddEditViewModel) {

    val newBook by addEditViewModel.newBook.observeAsState(true)
    val book by addEditViewModel.book.observeAsState(Book())

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Main)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(top = 80.dp)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            Text(
                text = if (newBook) "Add a new Book"
                else "Edit ${book.title} data",
                color = Secondary,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = book.title,
                onValueChange = {
                    addEditViewModel.updateBook(book.copy(title = it))
                },
                placeholder = { Text("Title") }
            )

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = book.author,
                onValueChange = {
                    addEditViewModel.updateBook(book.copy(author = it))
                },
                placeholder = { Text("Author") }
            )

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = book.year.toString(),
                onValueChange = {
                    val year = it.toIntOrNull()
                    if (year != null) {
                        addEditViewModel.updateBook(
                            book.copy(year = year)
                        )
                    }
                },
                placeholder = { Text("Year") }
            )

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = book.isbn,
                onValueChange = {
                    addEditViewModel.updateBook(book.copy(isbn = it))
                },
                placeholder = { Text("ISBN") }
            )

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = book.cover,
                onValueChange = {
                    addEditViewModel.updateBook(book.copy(cover = it))
                },
                placeholder = { Text("Cover") }
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Favourite?",
                    fontSize = 18.sp
                )

                Checkbox(
                    checked = book.fav,
                    onCheckedChange = {
                        addEditViewModel.updateBook(
                            book.copy(fav = it)
                        )
                    }
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Have you read it?",
                    fontSize = 18.sp
                )

                Checkbox(
                    checked = book.read,
                    onCheckedChange = {
                        addEditViewModel.updateBook(
                            book.copy(read = it)
                        )
                    }
                )
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    // Pendiente de conectar con el guardado
                }
            ) {
                Text(
                    text = "SAVE",
                    fontSize = 18.sp
                )
            }
        }
    }
}

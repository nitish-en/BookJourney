package com.enkay.bookjourney.feature.library.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.feature.library.ui.component.DroppedBookItem
import com.enkay.bookjourney.feature.library.ui.viewmodel.DroppedBooksViewModel
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DroppedBooksScreen(

    onBack: () -> Unit

) {

    val viewModel: DroppedBooksViewModel =
        hiltViewModel()

    val uiState by
    viewModel.uiState.collectAsState()

    var bookToDelete by remember {

        mutableStateOf<Book?>(null)

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text("Dropped Books")

                },

                navigationIcon = {

                    IconButton(

                        onClick = onBack

                    ) {

                        Icon(

                            imageVector =
                                Icons.AutoMirrored.Filled.ArrowBack,

                            contentDescription = null

                        )

                    }

                }

            )

        }

    ) { padding ->

        if (

            uiState.books.isEmpty()

        ) {

            Box(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentAlignment = Alignment.Center

            ) {

                Text(

                    "No dropped books."

                )

            }

        } else {

            LazyColumn(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp),

                contentPadding =
                    PaddingValues(16.dp)

            ) {

                items(uiState.books) { book ->

                    DroppedBookItem(

                        book = book,

                        onRestore = {

                            viewModel.restoreBook(book)

                        },

                        onDelete = {

                            bookToDelete = book

                        }

                    )

                }

            }

        }

    }

    bookToDelete?.let { book ->

        AlertDialog(

            onDismissRequest = {

                bookToDelete = null

            },

            title = {

                Text("Delete Book")

            },

            text = {

                Text(

                    "Are you sure you want to permanently delete \"${book.title}\"?\n\nThis action cannot be undone."

                )

            },

            confirmButton = {

                TextButton(

                    onClick = {

                        viewModel.deleteBook(book)

                        bookToDelete = null

                    }

                ) {

                    Text("Delete")

                }

            },

            dismissButton = {

                TextButton(

                    onClick = {

                        bookToDelete = null

                    }

                ) {

                    Text("Cancel")

                }

            }

        )

    }

}
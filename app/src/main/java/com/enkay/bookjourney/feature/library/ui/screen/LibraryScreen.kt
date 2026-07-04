package com.enkay.bookjourney.feature.library.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.core.design.component.BookCard
import com.enkay.bookjourney.feature.library.ui.event.LibraryUiEvent
import com.enkay.bookjourney.feature.library.ui.viewmodel.LibraryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(

    onNavigateToAddBook: () -> Unit,

    onNavigateToImportBook: () -> Unit,

    onNavigateToBook: (Long) -> Unit

){

    val viewModel: LibraryViewModel = hiltViewModel()

    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {

        viewModel.events.collect { event ->

            when (event) {

                LibraryUiEvent.NavigateToAddBook -> {
                    onNavigateToAddBook()
                }

                is LibraryUiEvent.NavigateToBook -> {
                    onNavigateToBook(event.bookId)
                }
            }
        }
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text("My Library")

                },

                actions = {

                    TextButton(

                        onClick = onNavigateToImportBook

                    ) {

                        Text("Import EPUB")

                    }

                }

            )
        },

        floatingActionButton = {

            FloatingActionButton(
                onClick = { viewModel.onAddBookClicked() }
            ) {

                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Book"
                )

            }
        }

    ) { padding ->

        if (uiState.books.isEmpty()) {

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),

                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                Text(
                    text = "📚 No books yet",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Start your reading journey by adding your first book.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

        } else {

            LazyColumn(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentPadding = PaddingValues(
                    top = 8.dp,
                    bottom = 80.dp
                ),

                verticalArrangement = Arrangement.spacedBy(8.dp)

            ) {

                items(uiState.books) { book ->

                    BookCard(
                        book = book,
                        onClick = {
                            viewModel.onBookClicked(book.id)
                        }
                    )
                }
            }
        }
    }
}
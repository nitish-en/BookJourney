package com.enkay.bookjourney.feature.library.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.core.design.component.BookJourneyTextField
import com.enkay.bookjourney.feature.library.ui.event.EditBookEvent
import com.enkay.bookjourney.feature.library.ui.viewmodel.EditBookViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditBookScreen(

    bookId: Long,
    onBookUpdated: () -> Unit,
    onBack: () -> Unit

) {

    val viewModel: EditBookViewModel = hiltViewModel()

    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(bookId) {
        viewModel.loadBook(bookId)
    }

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            if (event is EditBookEvent.Success) {
                onBookUpdated()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Book") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            BookJourneyTextField(
                value = uiState.title,
                label = "Title",
                onValueChange = viewModel::onTitleChange
            )

            BookJourneyTextField(
                value = uiState.author,
                label = "Author",
                onValueChange = viewModel::onAuthorChange
            )

            BookJourneyTextField(
                value = uiState.totalPages,
                label = "Total Pages",
                keyboardType = KeyboardType.Number,
                onValueChange = viewModel::onTotalPagesChange
            )

            BookJourneyTextField(
                value = uiState.currentPage,
                label = "Current Page",
                keyboardType = KeyboardType.Number,
                onValueChange = viewModel::onCurrentPageChange
            )

            Button(
                onClick = viewModel::updateBook,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Changes")
            }
        }
    }
}
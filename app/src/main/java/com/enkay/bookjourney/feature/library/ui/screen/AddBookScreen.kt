package com.enkay.bookjourney.feature.library.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.core.design.component.BookJourneyTextField
import com.enkay.bookjourney.feature.library.ui.event.AddBookUiEvent
import com.enkay.bookjourney.feature.library.ui.viewmodel.AddBookViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBookScreen(

    onBookSaved: () -> Unit,

    onBack: () -> Unit

) {

    val viewModel: AddBookViewModel =
        hiltViewModel()

    val uiState by
    viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {

        viewModel.events.collect { event ->

            when (event) {

                AddBookUiEvent.BookSaved -> {

                    onBookSaved()

                }

            }

        }

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text("Add Book")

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

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(
                    rememberScrollState()
                ),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)

        ) {

            Text(

                text =
                    "Add a new book to your personal library.",

                style =
                    MaterialTheme.typography.bodyLarge

            )

            BookJourneyTextField(

                value = uiState.title,

                label = "Title",

                onValueChange =
                    viewModel::onTitleChanged,

                modifier =
                    Modifier.fillMaxWidth()

            )

            BookJourneyTextField(

                value = uiState.author,

                label = "Author",

                onValueChange =
                    viewModel::onAuthorChanged,

                modifier =
                    Modifier.fillMaxWidth()

            )

            BookJourneyTextField(

                value = uiState.totalPages,

                label = "Total Pages",

                keyboardType =
                    KeyboardType.Number,

                onValueChange =
                    viewModel::onTotalPagesChanged,

                modifier =
                    Modifier.fillMaxWidth()

            )

            Button(

                onClick = {

                    viewModel.saveBook()

                },

                modifier =
                    Modifier.fillMaxWidth()

            ) {

                Text("Save Book")

            }

            uiState.error?.let {

                Text(

                    text = it,

                    color =
                        MaterialTheme.colorScheme.error

                )

            }

        }

    }

}
package com.enkay.bookjourney.feature.library.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.feature.library.ui.component.BookForm
import com.enkay.bookjourney.feature.library.ui.event.EditBookUiEvent
import com.enkay.bookjourney.feature.library.ui.viewmodel.EditBookViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditBookScreen(

    onBookUpdated: () -> Unit,

    onBookDeleted: () -> Unit,

    onBack: () -> Unit

) {

    val viewModel: EditBookViewModel =
        hiltViewModel()

    val uiState by
    viewModel.uiState.collectAsState()

    var showDeleteDialog by remember {

        mutableStateOf(false)

    }


    LaunchedEffect(Unit) {

        viewModel.events.collect { event ->

            when (event) {

                EditBookUiEvent.BookUpdated -> {

                    onBookUpdated()

                }

                EditBookUiEvent.BookDeleted -> {

                    onBookDeleted()

                }

            }

        }

    }

    if (showDeleteDialog) {

        AlertDialog(

            onDismissRequest = {

                showDeleteDialog = false

            },

            title = {

                Text("Mark as Dropped")

            },

            text = {

                Text(
                    "This book will be removed from your library and marked as Dropped. Your reading history will be preserved."
                )

            },

            confirmButton = {

                TextButton(

                    onClick = {

                        showDeleteDialog = false

                        viewModel.deleteBook()

                    }

                ) {

                    Text("Mark as Dropped")

                }

            },

            dismissButton = {

                TextButton(

                    onClick = {

                        showDeleteDialog = false

                    }

                ) {

                    Text("Cancel")

                }

            }

        )

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text("Edit Book")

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

        if (uiState.isLoading) {

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                verticalArrangement = Arrangement.Center

            ) {

                Text(

                    "Loading..."

                )

            }

        } else {

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp)
                    .verticalScroll(
                        rememberScrollState()
                    ),

                verticalArrangement =
                    Arrangement.spacedBy(20.dp)

            ) {

                BookForm(

                    title = uiState.title,

                    author = uiState.author,

                    totalPages = uiState.totalPages,

                    adjustCurrentPage = uiState.adjustCurrentPage,

                    currentPage = uiState.currentPage,

                    onTitleChanged = viewModel::onTitleChanged,

                    onAuthorChanged = viewModel::onAuthorChanged,

                    onTotalPagesChanged = viewModel::onTotalPagesChanged,

                    onAdjustCurrentPageChanged =
                        viewModel::onAdjustCurrentPageChanged,

                    onCurrentPageChanged =
                        viewModel::onCurrentPageChanged

                )

                Button(

                    onClick = {

                        viewModel.updateBook()

                    },

                    modifier =
                        Modifier.fillMaxWidth()

                ) {

                    Text(

                        "Update Book"

                    )

                }

                OutlinedButton(

                    onClick = {

                        showDeleteDialog = true

                    },

                    modifier =
                        Modifier.fillMaxWidth()

                ) {

                    Text(

                        "Mark as Dropped",

                        color =
                            MaterialTheme.colorScheme.error

                    )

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

}
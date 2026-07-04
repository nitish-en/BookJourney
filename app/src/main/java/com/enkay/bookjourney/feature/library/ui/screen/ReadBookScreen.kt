package com.enkay.bookjourney.feature.library.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.domain.model.ReadingDirection
import com.enkay.bookjourney.feature.library.ui.state.ReadBookUiState
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.ui.text.input.KeyboardType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadBookScreen(

    uiState: ReadBookUiState,

    onPagesChanged: (String) -> Unit,

    onDirectionChanged: (ReadingDirection) -> Unit,

    onSave: () -> Unit,

    onBack: () -> Unit

) {

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text("Read Book")

                },

                navigationIcon = {

                    IconButton(

                        onClick = onBack

                    ) {

                        Icon(

                            Icons.AutoMirrored.Filled.ArrowBack,

                            null

                        )

                    }

                }

            )

        }

    ) { padding ->

        Column(

            modifier = Modifier

                .padding(padding)

                .padding(20.dp)

                .fillMaxSize()

                .verticalScroll(

                    rememberScrollState()

                ),

            verticalArrangement =

                Arrangement.spacedBy(20.dp)

        ) {

            uiState.book?.let { book ->

                ProgressCard(

                    title = book.title,

                    author = book.author,

                    progress = uiState.progress,

                    progressText = uiState.progressText,

                    remaining = uiState.pagesRemaining

                )

                Text(

                    text = "Reading Mode",

                    style = MaterialTheme.typography.titleMedium

                )

                SingleChoiceSegmentedButtonRow(

                    modifier = Modifier.fillMaxWidth()

                ) {

                    SegmentedButton(

                        selected =
                            uiState.direction == ReadingDirection.FORWARD,

                        onClick = {

                            onDirectionChanged(

                                ReadingDirection.FORWARD

                            )

                        },

                        shape =
                            SegmentedButtonDefaults.itemShape(

                                index = 0,

                                count = 2

                            )

                    ) {

                        Text("Continue Reading")

                    }

                    SegmentedButton(

                        selected =
                            uiState.direction == ReadingDirection.REVISION,

                        onClick = {

                            onDirectionChanged(

                                ReadingDirection.REVISION

                            )

                        },

                        shape =
                            SegmentedButtonDefaults.itemShape(

                                index = 1,

                                count = 2

                            )

                    ) {

                        Text("Revision")

                    }

                }

                    OutlinedTextField(

                        value = uiState.pagesRead,

                        onValueChange = onPagesChanged,

                        modifier = Modifier.fillMaxWidth(),

                        label = {

                            Text(

                                if (

                                    uiState.direction == ReadingDirection.FORWARD

                                ) {

                                    "Pages to read"

                                } else {

                                    "Pages to revise"

                                }

                            )

                        },

                        singleLine = true,

                        keyboardOptions =

                            KeyboardOptions(

                                keyboardType =

                                    KeyboardType.Number

                            )

                    )

                if (uiState.error != null) {

                    Text(

                        text = uiState.error,

                        color = MaterialTheme.colorScheme.error,

                        style = MaterialTheme.typography.bodyMedium

                    )

                }

                Text(

                    text =

                        if (

                            uiState.direction == ReadingDirection.FORWARD

                        ) {

                            "Current progress: Page ${uiState.book?.currentPage ?: 0}"

                        } else {

                            "You can revise up to Page ${uiState.book?.currentPage ?: 0}"

                        },

                    style = MaterialTheme.typography.bodySmall,

                    color = MaterialTheme.colorScheme.onSurfaceVariant

                )

                    ElevatedCard(

                        modifier = Modifier.fillMaxWidth()

                    ) {

                        Column(

                            modifier = Modifier.padding(20.dp),

                            verticalArrangement =

                                Arrangement.spacedBy(8.dp)

                        ) {

                            Text(

                                text = "Preview",

                                style =

                                    MaterialTheme.typography.titleMedium

                            )

                            Text(

                                text =

                                    "After today's session",

                                style =

                                    MaterialTheme.typography.bodyMedium

                            )

                            LinearProgressIndicator(

                                progress = {

                                    uiState.progress

                                },

                                modifier = Modifier.fillMaxWidth()

                            )

                            Text(

                                text =

                                    uiState.progressText,

                                style =

                                    MaterialTheme.typography.headlineSmall

                            )

                            Text(

                                text =

                                    "${(uiState.progress * 100).toInt()}% completed",

                                style =

                                    MaterialTheme.typography.bodyMedium,

                                color =

                                    MaterialTheme.colorScheme.primary

                            )

                        }

                    }

                    Button(

                        onClick = onSave,

                        modifier = Modifier.fillMaxWidth()

                    ) {

                        Text("Save Session")

                    }

                }

        }

    }

}

@Composable
private fun ProgressCard(

    title: String,

    author: String,

    progress: Float,

    progressText: String,

    remaining: Int

) {

    ElevatedCard(

        modifier = Modifier.fillMaxWidth()

    ) {

        Column(

            modifier = Modifier.padding(20.dp),

            verticalArrangement =

                Arrangement.spacedBy(10.dp)

        ) {

            Text(

                text = title,

                style =

                    MaterialTheme.typography.headlineSmall

            )

            Text(

                text = author,

                style =

                    MaterialTheme.typography.bodyMedium,

                color =

                    MaterialTheme.colorScheme.onSurfaceVariant

            )

            LinearProgressIndicator(

                progress = { progress },

                modifier = Modifier.fillMaxWidth()

            )

            Text(

                text = progressText,

                style =

                    MaterialTheme.typography.titleMedium

            )

            Text(

                text =

                    "$remaining pages remaining",

                style =

                    MaterialTheme.typography.bodyMedium,

                color =

                    MaterialTheme.colorScheme.primary

            )

        }

    }

}
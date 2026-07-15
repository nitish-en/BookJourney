package com.enkay.bookjourney.feature.dashboard.ui.screen

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.core.design.component.FeatureCard
import com.enkay.bookjourney.feature.dashboard.ui.viewmodel.DashboardViewModel
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.platform.LocalContext
import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.model.BookFileType
import com.enkay.bookjourney.feature.dashboard.ui.component.ContinueReadingCard
import com.enkay.bookjourney.feature.reader.ui.ReaderActivity


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(

    onLibraryClick: () -> Unit,

    onContinueReadingClick: (Book) -> Unit = {},

    onJournalClick: () -> Unit = {},

    onStatisticsClick: () -> Unit = {},

    onSettingsClick: () -> Unit

) {

    val context = LocalContext.current

    val viewModel: DashboardViewModel =
        hiltViewModel()

    val uiState by
    viewModel.uiState.collectAsState()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Dashboard")
                },

                actions = {

                    IconButton(
                        onClick = onSettingsClick
                    ) {

                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = "Settings"
                        )
                    }
                }
            )
        }

    ) { it ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(24.dp)
                .verticalScroll(
                    rememberScrollState()
                ),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)

        ) {

            Text(

                text = uiState.greeting,

                style =
                    MaterialTheme.typography.headlineMedium

            )

            if (uiState.fullName.isNotBlank()) {

                Text(

                    text = uiState.fullName,

                    style =
                        MaterialTheme.typography.headlineSmall,

                    color =
                        MaterialTheme.colorScheme.primary

                )

            }

            Text(

                text = "Continue your reading journey.",

                style =
                    MaterialTheme.typography.bodyLarge

            )

            Spacer(
                Modifier.height(8.dp)
            )

            FeatureCard(

                title = "My Library",

                subtitle = "View and manage your books",

                icon = Icons.AutoMirrored.Rounded.MenuBook,

                onClick = onLibraryClick

            )

            val continueSubtitle =

                uiState.currentReadingBook?.let { book ->

                    val progress =

                        if (book.totalPages == 0) {

                            0

                        } else {

                            (book.currentPage * 100) / book.totalPages

                        }

                    val remainingPages =

                        (book.totalPages - book.currentPage)

                            .coerceAtLeast(0)

                    "${book.title}\nPage ${book.currentPage} of ${book.totalPages} • $progress% complete • $remainingPages pages left"

                } ?: "No active book"

            uiState.currentReadingBook?.let { book ->

                ContinueReadingCard(

                    book = book,

                    onClick = {

                        if (book.fileType == BookFileType.EPUB) {

                            val intent = Intent(
                                context,
                                ReaderActivity::class.java
                            )

                            intent.putExtra("bookId", book.id)

                            context.startActivity(intent)

                        } else {

                            onContinueReadingClick(book)

                        }

                    }

                )

            } ?: FeatureCard(

                title = "Continue Reading",

                subtitle = "No active book",

                icon = Icons.Rounded.Book,

                onClick = {}

            )

            FeatureCard(

                title = "Journal",

                subtitle = "Write today's reflection",

                icon = Icons.Rounded.EditNote,

                onClick = onJournalClick

            )

            FeatureCard(

                title = "Statistics",

                subtitle = "Reading insights",

                icon = Icons.Rounded.BarChart,

                onClick = onStatisticsClick

            )

        }

    }

}
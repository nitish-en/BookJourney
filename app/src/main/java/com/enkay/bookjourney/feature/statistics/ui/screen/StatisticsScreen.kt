package com.enkay.bookjourney.feature.statistics.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Timelapse
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.feature.statistics.ui.component.ProgressSummaryCard
import com.enkay.bookjourney.feature.statistics.ui.component.StatisticCard
import com.enkay.bookjourney.feature.statistics.ui.viewmodel.StatisticsViewModel

data class StatisticItem(
    val title: String,
    val value: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(

    onBack: () -> Unit

) {

    val viewModel: StatisticsViewModel =
        hiltViewModel()

    val uiState by
    viewModel.uiState.collectAsState()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text("Reading Statistics")

                },

                navigationIcon = {

                    IconButton(onClick = onBack) {

                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            null
                        )

                    }

                }

            )

        }

    ) { padding ->

        if (uiState.isLoading) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {

                CircularProgressIndicator()

            }

        } else {

            val stats = uiState.statistics

            val cards = listOf(

                StatisticItem(
                    "Total Books",
                    stats.totalBooks.toString(),
                    Icons.Rounded.Book
                ),

                StatisticItem(
                    "Reading",
                    stats.readingBooks.toString(),
                    Icons.Rounded.MenuBook
                ),

                StatisticItem(
                    "Completed",
                    stats.completedBooks.toString(),
                    Icons.Rounded.CheckCircle
                ),

                StatisticItem(
                    "To Read",
                    stats.toReadBooks.toString(),
                    Icons.Rounded.Schedule
                ),

                StatisticItem(
                    "Dropped",
                    stats.droppedBooks.toString(),
                    Icons.Rounded.Close
                ),

                StatisticItem(
                    "Pages Read",
                    stats.totalPagesRead.toString(),
                    Icons.Rounded.Description
                ),

                StatisticItem(
                    "Sessions",
                    stats.totalReadingSessions.toString(),
                    Icons.Rounded.Timelapse
                ),

                StatisticItem(
                    "Avg Pages",
                    "%.1f".format(stats.averagePagesPerSession),
                    Icons.Rounded.AutoStories
                )

            )

            LazyColumn(

                modifier = Modifier
                    .padding(padding)
                    .padding(horizontal = 16.dp)

            ) {

                item {

                    Spacer(Modifier.height(16.dp))

                    ProgressSummaryCard(

                        progress =
                            stats.completionProgress,

                        progressText =
                            stats.completionText

                    )

                    Spacer(Modifier.height(20.dp))

                }

                item {

                    LazyVerticalGrid(

                        columns = GridCells.Fixed(2),

                        modifier = Modifier.height(900.dp),

                        userScrollEnabled = false,

                        horizontalArrangement =
                            Arrangement.spacedBy(16.dp),

                        verticalArrangement =
                            Arrangement.spacedBy(16.dp)

                    ) {

                        items(cards) {

                            StatisticCard(

                                title = it.title,

                                value = it.value,

                                icon = it.icon

                            )

                        }

                    }

                }

            }

        }

    }

}
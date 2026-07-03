package com.enkay.bookjourney.feature.statistics.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import com.enkay.bookjourney.feature.statistics.ui.model.StatisticsCategory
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

    val category: StatisticsCategory,

    val title: String,

    val value: String,

    val icon: ImageVector

)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(

    onBack: () -> Unit,

    onStatisticClick: (StatisticsCategory) -> Unit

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
                    category = StatisticsCategory.TOTAL_BOOKS,
                    title = "Total Books",
                    value = stats.totalBooks.toString(),
                    icon = Icons.Rounded.Book
                ),

                StatisticItem(
                    category = StatisticsCategory.READING,
                    title = "Reading",
                    value = stats.readingBooks.toString(),
                    icon = Icons.Rounded.MenuBook
                ),

                StatisticItem(
                    category = StatisticsCategory.COMPLETED,
                    title = "Completed",
                    value = stats.completedBooks.toString(),
                    icon = Icons.Rounded.CheckCircle
                ),

                StatisticItem(
                    category = StatisticsCategory.TO_READ,
                    title = "To Read",
                    value = stats.toReadBooks.toString(),
                    icon = Icons.Rounded.Schedule
                ),

                StatisticItem(
                    category = StatisticsCategory.DROPPED,
                    title = "Dropped",
                    value = stats.droppedBooks.toString(),
                    icon = Icons.Rounded.Close
                ),

                StatisticItem(
                    category = StatisticsCategory.PAGES_READ,
                    title = "Pages Read",
                    value = stats.totalPagesRead.toString(),
                    Icons.Rounded.Description
                ),

                StatisticItem(
                    category = StatisticsCategory.SESSIONS,
                    title = "Sessions",
                    value = stats.totalReadingSessions.toString(),
                    Icons.Rounded.Timelapse
                ),

                StatisticItem(
                    category = StatisticsCategory.AVERAGE_PAGES,
                    title = "Avg Pages",
                    value = "%.1f".format(stats.averagePagesPerSession),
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

                                icon = it.icon,

                                onClick = {

                                    onStatisticClick(it.category)

                                }

                            )

                        }

                    }

                }

            }

        }

    }

}
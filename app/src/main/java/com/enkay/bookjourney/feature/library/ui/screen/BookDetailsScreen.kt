package com.enkay.bookjourney.feature.library.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.feature.library.ui.state.BookDetailsUiState
import com.enkay.bookjourney.domain.model.ReadingStatus
import com.enkay.bookjourney.feature.library.ui.component.ReadingHistoryItem
import com.enkay.bookjourney.feature.library.ui.component.StatisticRow
import kotlin.math.roundToInt
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import android.content.Intent
import androidx.compose.ui.platform.LocalContext
import com.enkay.bookjourney.domain.model.BookFileType
import com.enkay.bookjourney.feature.reader.ui.ReaderActivity




@Composable
fun BookDetailsScreen(

    uiState: BookDetailsUiState,

    onEditClick: (Long) -> Unit,

    onReadClick: (Long) -> Unit

){

    val book = uiState.book
    val context = LocalContext.current


    if (book == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val progress =
        if (book.totalPages == 0) 0f
        else book.currentPage.toFloat() / book.totalPages.toFloat()

    val statusColor = when (book.status) {

        ReadingStatus.TO_READ -> Color(0xFF1976D2)
        ReadingStatus.READING -> Color(0xFF2E7D32)
        ReadingStatus.COMPLETED -> Color(0xFF7B1FA2)
        ReadingStatus.DROPPED -> Color(0xFF757575)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Header
        Row(verticalAlignment = Alignment.CenterVertically) {

            Box(
                modifier = Modifier
                    .size(80.dp, 110.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Rounded.MenuBook,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(40.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {

                Text(
                    text = book.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = book.author,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Status
        AssistChip(
            onClick = {},
            label = {
                Text(
                    when (book.status) {
                        ReadingStatus.TO_READ -> "To Read"
                        ReadingStatus.READING -> "Reading"
                        ReadingStatus.COMPLETED -> "Completed"
                        ReadingStatus.DROPPED -> "Dropped"
                    }
                )
            },
            colors = AssistChipDefaults.assistChipColors(
                containerColor = statusColor.copy(alpha = 0.15f),
                labelColor = statusColor
            )
        )

        // Progress
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth(),
                color = statusColor,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text("${book.currentPage} / ${book.totalPages} pages")

                Text(
                    "${(progress * 100).roundToInt()}%",
                    fontWeight = FontWeight.Bold,
                    color = statusColor
                )
            }

            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement = Arrangement.spacedBy(12.dp)

            ) {

                Button(

                    onClick = {

                        when (book.fileType) {

                            BookFileType.MANUAL -> {

                                onReadClick(book.id)

                            }

                            BookFileType.EPUB -> {

                                val intent = Intent(
                                    context,
                                    ReaderActivity::class.java
                                )

                                intent.putExtra(
                                    "bookId",
                                    book.id
                                )

                                context.startActivity(intent)

                            }

                            BookFileType.PDF -> {

                                // PDF reader will be added later.
                                // For now treat it like a manual book.
                                onReadClick(book.id)

                            }

                        }

                    },

                    modifier = Modifier.weight(1f)

                ) {

                    Text(
                        when (book.fileType) {

                            BookFileType.MANUAL -> "Continue Physical Reading"

                            BookFileType.EPUB -> "Read eBook"

                            BookFileType.PDF -> "Read PDF"

                        }
                    )

                }

                OutlinedButton(

                    onClick = {

                        onEditClick(book.id)

                    },

                    modifier = Modifier.weight(1f)

                ) {

                    Text("Edit Book")

                }

            }
        }

        HorizontalDivider()


        Text(
            text = "Reading Statistics",
            style = MaterialTheme.typography.titleLarge
        )

        val sessions = uiState.readingHistory.size

        val pagesRead =
            uiState.readingHistory.sumOf { it.pagesRead }

        val average =
            if (sessions == 0) 0
            else pagesRead / sessions

        ElevatedCard(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                StatisticRow(
                    "Reading Sessions",
                    sessions.toString()
                )

                StatisticRow(
                    "Pages Read",
                    pagesRead.toString()
                )

                StatisticRow(
                    "Average / Session",
                    average.toString()
                )
            }
        }

        HorizontalDivider()

        Text(

            text = "Reading History",

            style = MaterialTheme.typography.titleLarge

        )

        Spacer(

            modifier = Modifier.height(8.dp)

        )

        if (uiState.readingHistory.isEmpty()) {

            Text(

                "No reading sessions yet.",

                color =
                    MaterialTheme.colorScheme.onSurfaceVariant

            )

        } else {

            Column(

                verticalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                uiState.readingHistory

                    .sortedByDescending {

                        it.createdAt

                    }

                    .forEach { session ->

                        ReadingHistoryItem(session)

                    }

            }

        }

        Text(
            text = "Keep going! Consistency is the key to finishing books.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
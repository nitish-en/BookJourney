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
import kotlin.math.roundToInt

@Composable
fun BookDetailsScreen(

    uiState: BookDetailsUiState,

    onEditClick: (Long) -> Unit

) {

    val book = uiState.book ?: return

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

            Button(
                onClick = {
                    onEditClick(book.id)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Edit Book")
            }
        }

        Divider()

        Text(
            text = "Keep going! Consistency is the key to finishing books.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
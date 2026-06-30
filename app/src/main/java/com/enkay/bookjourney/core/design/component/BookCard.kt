package com.enkay.bookjourney.core.design.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.model.ReadingStatus
import kotlin.math.roundToInt

@Composable
fun BookCard(

    book: Book,

    onClick: () -> Unit

) {

    val progress =

        if (book.totalPages == 0) {

            0f

        } else {

            book.currentPage.toFloat() /
                    book.totalPages.toFloat()

        }

    val statusColor = when (book.status) {

        ReadingStatus.TO_READ ->
            Color(0xFF1976D2)

        ReadingStatus.READING ->
            Color(0xFF2E7D32)

        ReadingStatus.COMPLETED ->
            Color(0xFF7B1FA2)

        ReadingStatus.DROPPED ->
            Color(0xFF757575)

    }

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = onClick),

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)

        ) {

            Box(

                modifier = Modifier
                    .size(70.dp, 95.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        MaterialTheme.colorScheme.primaryContainer
                    ),

                contentAlignment = Alignment.Center

            ) {

                Icon(

                    imageVector =
                        Icons.AutoMirrored.Rounded.MenuBook,

                    contentDescription = null,

                    tint =
                        MaterialTheme.colorScheme.primary,

                    modifier = Modifier.size(36.dp)

                )

            }

            Spacer(
                modifier = Modifier.width(16.dp)
            )

            Column(

                modifier = Modifier.weight(1f),

                verticalArrangement =
                    Arrangement.spacedBy(8.dp)

            ) {

                Text(

                    text = book.title,

                    style =
                        MaterialTheme.typography.titleMedium,

                    fontWeight = FontWeight.Bold,

                    maxLines = 2

                )

                Text(

                    text = book.author,

                    style =
                        MaterialTheme.typography.bodyMedium,

                    color =
                        MaterialTheme.colorScheme.onSurfaceVariant

                )

                AssistChip(

                    onClick = { },

                    enabled = false,

                    label = {

                        Text(

                            text = when (book.status) {

                                ReadingStatus.TO_READ ->
                                    "To Read"

                                ReadingStatus.READING ->
                                    "Reading"

                                ReadingStatus.COMPLETED ->
                                    "Completed"

                                ReadingStatus.DROPPED ->
                                    "Dropped"

                            }

                        )

                    },

                    colors = AssistChipDefaults.assistChipColors(

                        disabledContainerColor =
                            statusColor.copy(alpha = 0.15f),

                        disabledLabelColor =
                            statusColor

                    )

                )

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    verticalAlignment =
                        Alignment.CenterVertically

                ) {

                    LinearProgressIndicator(

                        progress = { progress },

                        modifier = Modifier.weight(1f),

                        color = statusColor,

                        trackColor =
                            MaterialTheme.colorScheme.surfaceVariant

                    )

                    Spacer(
                        modifier = Modifier.width(12.dp)
                    )

                    Text(

                        text =
                            "${(progress * 100).roundToInt()}%",

                        fontWeight = FontWeight.SemiBold,

                        color = statusColor

                    )

                }

                Text(

                    text =
                        "${book.currentPage} of ${book.totalPages} pages",

                    style =
                        MaterialTheme.typography.labelMedium,

                    color =
                        MaterialTheme.colorScheme.onSurfaceVariant

                )

            }

        }

    }

}
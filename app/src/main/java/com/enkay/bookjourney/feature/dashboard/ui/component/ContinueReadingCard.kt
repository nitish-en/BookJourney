package com.enkay.bookjourney.feature.dashboard.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.domain.model.Book

@Composable
fun ContinueReadingCard(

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

    val percentage =

        (progress * 100).toInt()

    val remaining =

        (book.totalPages - book.currentPage)

            .coerceAtLeast(0)

    ElevatedCard(

        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),

        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 4.dp
        )

    ) {

        Column(

            modifier = Modifier.padding(20.dp),

            verticalArrangement =
                Arrangement.spacedBy(12.dp)

        ) {

            Row(

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                Icon(

                    imageVector = Icons.Rounded.Book,

                    contentDescription = null,

                    modifier = Modifier.size(40.dp),

                    tint = MaterialTheme.colorScheme.primary

                )

                Column {

                    Text(

                        text = "Continue Reading",

                        style =
                            MaterialTheme.typography.titleMedium,

                        color =
                            MaterialTheme.colorScheme.primary

                    )

                    Text(

                        text = book.title,

                        style =
                            MaterialTheme.typography.titleLarge,

                        fontWeight = FontWeight.Bold

                    )

                    Text(

                        text = book.author,

                        style =
                            MaterialTheme.typography.bodyMedium,

                        color =
                            MaterialTheme.colorScheme.onSurfaceVariant

                    )

                }

            }

            LinearProgressIndicator(

                progress = { progress },

                modifier = Modifier.fillMaxWidth()

            )

            Text(

                text = "$percentage% Complete",

                style =
                    MaterialTheme.typography.bodyMedium,

                fontWeight = FontWeight.SemiBold

            )

            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween

            ) {

                Text(

                    "Page ${book.currentPage} / ${book.totalPages}"

                )

                Text(

                    "$remaining left"

                )

            }

        }

    }

}
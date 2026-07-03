package com.enkay.bookjourney.feature.library.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.domain.model.Book
import kotlin.math.roundToInt

@Composable
fun DroppedBookItem(

    book: Book,

    onRestore: () -> Unit,

    onDelete: () -> Unit

) {

    val progress =

        if (book.totalPages == 0)

            0f

        else

            book.currentPage.toFloat() /
                    book.totalPages.toFloat()

    ElevatedCard(

        modifier = Modifier.fillMaxWidth()

    ) {

        Column(

            modifier = Modifier.padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(12.dp)

        ) {

            Text(

                book.title,

                style =
                    MaterialTheme.typography.titleMedium,

                fontWeight = FontWeight.Bold

            )

            Text(book.author)

            LinearProgressIndicator(

                progress = { progress },

                modifier =
                    Modifier.fillMaxWidth()

            )

            Text(

                "${book.currentPage} / ${book.totalPages} pages (${(progress * 100).roundToInt()}%)"

            )

            Row(

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                Button(

                    onClick = onRestore,

                    modifier = Modifier.weight(1f)

                ) {

                    Text("Restore")

                }

                OutlinedButton(

                    onClick = onDelete,

                    modifier = Modifier.weight(1f)

                ) {

                    Text("Delete")

                }

            }

        }

    }

}
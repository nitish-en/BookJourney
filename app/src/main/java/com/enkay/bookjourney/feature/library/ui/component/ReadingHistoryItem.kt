package com.enkay.bookjourney.feature.library.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.domain.model.ReadingDirection
import com.enkay.bookjourney.domain.model.ReadingSession
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ReadingHistoryItem(

    session: ReadingSession

) {

    val formatter =

        SimpleDateFormat(

            "dd MMM yyyy",

            Locale.getDefault()

        )

    ElevatedCard(

        modifier = Modifier.fillMaxWidth()

    ) {

        Row(

            modifier = Modifier
                .padding(16.dp),

            horizontalArrangement =
                Arrangement.spacedBy(16.dp)

        ) {

            Icon(

                imageVector =

                    if (

                        session.direction ==
                        ReadingDirection.FORWARD

                    )

                        Icons.Rounded.MenuBook

                    else

                        Icons.Rounded.Refresh,

                contentDescription = null

            )

            Column(

                verticalArrangement =
                    Arrangement.spacedBy(4.dp)

            ) {

                Text(

                    if (

                        session.direction ==
                        ReadingDirection.FORWARD

                    )

                        "Reading Session"

                    else

                        "Revision Session",

                    style =
                        MaterialTheme.typography.titleMedium

                )

                Text(

                    "Page ${session.startPage} → ${session.endPage}"

                )

                Text(

                    "${session.pagesRead} pages"

                )

                Text(

                    formatter.format(

                        Date(session.createdAt)

                    ),

                    style =
                        MaterialTheme.typography.bodySmall

                )

            }

        }

    }

}
package com.enkay.bookjourney.feature.statistics.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ProgressSummaryCard(

    progress: Float,

    progressText: String

) {

    ElevatedCard(

        modifier = Modifier.fillMaxWidth()

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            verticalArrangement =
                Arrangement.spacedBy(12.dp)

        ) {

            Text(

                text = "Reading Progress",

                style =
                    MaterialTheme.typography.titleLarge,

                fontWeight = FontWeight.Bold

            )

            LinearProgressIndicator(

                progress = { progress },

                modifier =
                    Modifier.fillMaxWidth()

            )

            Text(

                text = progressText,

                style =
                    MaterialTheme.typography.bodyLarge

            )

            Text(

                text =
                    "${(progress * 100).toInt()}% Complete",

                style =
                    MaterialTheme.typography.titleMedium,

                color =
                    MaterialTheme.colorScheme.primary

            )

        }

    }

}
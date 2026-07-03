package com.enkay.bookjourney.feature.statistics.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Icon
import androidx.compose.foundation.clickable

@Composable
fun StatisticCard(

    title: String,

    value: String,

    icon: ImageVector,

    modifier: Modifier = Modifier,

    onClick: (() -> Unit)? = null

) {

    ElevatedCard(

        modifier =
            modifier.then(

                if (onClick != null) {

                    Modifier.clickable {

                        onClick()

                    }

                } else {

                    Modifier

                }

            ),

        elevation = CardDefaults.cardElevation(3.dp)

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.spacedBy(10.dp)

        ) {

            Icon(

                imageVector = icon,

                contentDescription = null,

                tint = MaterialTheme.colorScheme.primary

            )

            Text(

                title,

                style = MaterialTheme.typography.bodyMedium

            )

            Text(

                value,

                style = MaterialTheme.typography.headlineSmall,

                fontWeight = FontWeight.Bold

            )

        }

    }

}
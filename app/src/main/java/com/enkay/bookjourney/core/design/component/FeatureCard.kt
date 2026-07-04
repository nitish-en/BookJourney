package com.enkay.bookjourney.core.design.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@Composable
fun FeatureCard(

    title: String,

    subtitle: String,

    icon: ImageVector,

    modifier: Modifier = Modifier,

    onClick: () -> Unit

) {

    Card(

        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            verticalAlignment = Alignment.CenterVertically

        ) {

            Icon(

                imageVector = icon,

                contentDescription = null

            )

            Spacer(
                Modifier.width(16.dp)
            )

            Column(

                modifier = Modifier.weight(1f)

            ) {

                Text(

                    text = title,

                    style = MaterialTheme.typography.titleMedium

                )

                Spacer(
                    Modifier.height(4.dp)
                )

                Text(

                    text = subtitle,

                    style = MaterialTheme.typography.bodyMedium,

                    maxLines = 3,

                    overflow = TextOverflow.Ellipsis

                )

            }

            Icon(

                imageVector =
                    Icons.AutoMirrored.Filled.KeyboardArrowRight,

                contentDescription = null

            )

        }

    }

}
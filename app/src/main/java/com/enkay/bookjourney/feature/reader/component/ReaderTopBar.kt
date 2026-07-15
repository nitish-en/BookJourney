package com.enkay.bookjourney.feature.reader.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ReaderTopBar(

    title: String,

    onBack: () -> Unit,

    onSettings: () -> Unit

) {

    Surface(
        tonalElevation = 4.dp
    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(horizontal = 12.dp),

            verticalAlignment = Alignment.CenterVertically

        ) {

            IconButton(
                onClick = onBack
            ) {

                Icon(
                    Icons.Rounded.ArrowBack,
                    null
                )

            }

            Text(

                text = title,

                modifier = Modifier.weight(1f),

                maxLines = 1,

                style = MaterialTheme.typography.titleMedium

            )

            IconButton(

                onClick = onSettings

            ) {

                Icon(

                    Icons.Rounded.Settings,

                    null

                )

            }

        }

    }

}
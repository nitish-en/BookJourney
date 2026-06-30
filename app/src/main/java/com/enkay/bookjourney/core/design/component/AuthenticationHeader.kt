package com.enkay.bookjourney.core.design.component

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AuthenticationHeader() {

    Text(
        text = "📚",
        style = MaterialTheme.typography.displayMedium
    )

    Spacer(
        modifier = Modifier.height(12.dp)
    )

    Text(
        text = "BookJourney",
        style = MaterialTheme.typography.headlineMedium
    )

    Text(
        text = "Build a Better You",
        style = MaterialTheme.typography.bodyMedium
    )

    Spacer(
        modifier = Modifier.height(40.dp)
    )
}
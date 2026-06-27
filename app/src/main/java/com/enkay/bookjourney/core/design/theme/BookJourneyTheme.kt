package com.enkay.bookjourney.core.design.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val BookJourneyColors = lightColorScheme()

@Composable
fun BookJourneyTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BookJourneyColors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
package com.enkay.bookjourney.core.design.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val BookJourneyColors = lightColorScheme(
    primary = EmeraldGreen,
    secondary = RoyalBlue,
    tertiary = Gold,
    background = Background,
    surface = Surface,
    onBackground = OnBackground,
    onSurface = OnSurface
)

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
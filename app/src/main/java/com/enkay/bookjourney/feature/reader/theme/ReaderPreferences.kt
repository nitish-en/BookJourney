package com.enkay.bookjourney.feature.reader.theme

data class ReaderPreferences(

    val fontScale: Float = 1f,

    val lineHeight: Double = 1.7,

    val wordSpacing: Double = 1.0,

    val letterSpacing: Double = 0.0,

    val margin: Double = 20.0,

    val publisherStyles: Boolean = false,

    val theme: ReaderTheme = ReaderTheme.PAPER

)
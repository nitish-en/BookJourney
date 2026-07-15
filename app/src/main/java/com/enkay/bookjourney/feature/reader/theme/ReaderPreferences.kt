package com.enkay.bookjourney.feature.reader.theme

data class ReaderPreferences(

    val fontScale: Float = 1f,

    val lineHeight: Double = 1.6,

    //val margin: Double = 20.0,

    val paragraphSpacing: Double = 1.2,

    val paragraphIndent: Double = 1.5,

    val publisherStyles: Boolean = false,

    val theme: ReaderTheme = ReaderTheme.PAPER

)
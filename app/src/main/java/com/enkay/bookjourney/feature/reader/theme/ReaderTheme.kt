package com.enkay.bookjourney.feature.reader.theme

import androidx.compose.ui.graphics.Color

enum class ReaderTheme(

    val background: Color,

    val text: Color

) {

    PAPER(

        background = Color(0xFFF7F2E8),

        text = Color(0xFF202020)

    ),

    SEPIA(

        background = Color(0xFFF2E4C8),

        text = Color(0xFF3A2E20)

    ),

    DARK(

        background = Color(0xFF1A1A1A),

        text = Color(0xFFE8E8E8)

    )

}
package com.enkay.bookjourney.feature.library.ui.state

import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.model.ReadingDirection

data class ReadBookUiState(

    val book: Book? = null,

    val direction: ReadingDirection =
        ReadingDirection.FORWARD,

    val pagesRead: String = "",

    val previewPage: Int = 0,

    val isSaving: Boolean = false,

    val error: String? = null

) {

    val progress: Float

        get() =

            if (

                book == null ||

                book.totalPages == 0

            ) {

                0f

            } else {

                previewPage.toFloat() /

                        book.totalPages

            }

    val progressText: String

        get() =

            if (

                book == null

            ) {

                ""

            } else {

                "$previewPage / ${book.totalPages}"

            }

    val pagesRemaining: Int

        get() =

            if (

                book == null

            ) {

                0

            } else {

                (book.totalPages - previewPage)
                    .coerceAtLeast(0)

            }

}
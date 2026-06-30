package com.enkay.bookjourney.core.validation

object BookValidator {

    fun validate(

        title: String,

        author: String,

        totalPages: String

    ): BookValidationResult {

        if (title.isBlank()) {

            return BookValidationResult.Error(
                "Title is required."
            )

        }

        if (author.isBlank()) {

            return BookValidationResult.Error(
                "Author is required."
            )

        }

        if (totalPages.isBlank()) {

            return BookValidationResult.Error(
                "Total pages are required."
            )

        }

        val pages = totalPages.toIntOrNull()

        if (pages == null || pages <= 0) {

            return BookValidationResult.Error(
                "Enter a valid number of pages."
            )

        }

        return BookValidationResult.Success

    }

}
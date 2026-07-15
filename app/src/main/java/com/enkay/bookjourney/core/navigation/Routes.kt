package com.enkay.bookjourney.core.navigation

object Routes {

    const val SPLASH = "splash"

    const val LOGIN = "login"

    const val REGISTER = "register"

    const val DASHBOARD = "dashboard"

    const val SETTINGS = "settings"

    const val LIBRARY = "library"

    const val ADD_BOOK = "add_book"

    const val IMPORT_BOOK = "import_book"

    const val BOOK_DETAILS = "book_details/{bookId}"

    fun bookDetails(bookId: Long): String =
        "book_details/$bookId"

    const val EDIT_BOOK = "edit_book/{bookId}"

    fun editBook(bookId: Long): String =
        "edit_book/$bookId"

    // NEW

    const val READ_BOOK = "read_book/{bookId}"

    fun readBook(bookId: Long): String =
        "read_book/$bookId"


    const val STATISTICS = "statistics"

    const val DROPPED_BOOKS = "dropped_books"

    const val READER = "reader/{bookId}"

    fun reader(bookId: Long) = "reader/$bookId"

}
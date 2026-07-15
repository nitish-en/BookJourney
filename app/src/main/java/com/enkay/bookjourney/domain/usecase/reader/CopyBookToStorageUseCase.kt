package com.enkay.bookjourney.domain.usecase.reader

import android.content.Context
import android.net.Uri
import java.io.File
import javax.inject.Inject

class CopyBookToStorageUseCase @Inject constructor() {

    suspend operator fun invoke(

        context: Context,

        uri: Uri

    ): File {

        val booksDir = File(context.filesDir, "books")

        if (!booksDir.exists()) {
            booksDir.mkdirs()
        }

        val fileName =
            "book_${System.currentTimeMillis()}.epub"

        val destination =
            File(booksDir, fileName)

        context.contentResolver.openInputStream(uri).use { input ->

            requireNotNull(input)

            destination.outputStream().use { output ->

                input.copyTo(output)

            }

        }

        return destination

    }

}
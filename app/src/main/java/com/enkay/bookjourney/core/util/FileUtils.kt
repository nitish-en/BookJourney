package com.enkay.bookjourney.core.util

import android.content.Context
import android.net.Uri
import java.io.File

fun Uri.copyToCache(
    context: Context
): File {

    val file = File(
        context.cacheDir,
        "current_book"
    )

    context.contentResolver.openInputStream(this)?.use { input ->
        file.outputStream().use { output ->
            input.copyTo(output)
        }
    }

    return file

}
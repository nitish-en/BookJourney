package com.enkay.bookjourney.data.local.converter

import androidx.room.TypeConverter
import com.enkay.bookjourney.domain.model.BookFileType

class BookFileTypeConverter {

    @TypeConverter
    fun fromBookFileType(type: BookFileType): String {

        return type.name

    }

    @TypeConverter
    fun toBookFileType(value: String): BookFileType {

        return try {

            BookFileType.valueOf(value)

        } catch (e: Exception) {

            BookFileType.MANUAL

        }

    }

}
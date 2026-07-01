package com.enkay.bookjourney.feature.library.ui.component


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.core.design.component.BookJourneyTextField

@Composable
fun BookForm(

    title: String,

    author: String,

    totalPages: String,

    onTitleChanged: (String) -> Unit,

    onAuthorChanged: (String) -> Unit,

    onTotalPagesChanged: (String) -> Unit,

    modifier: Modifier = Modifier

) {

    Column(

        modifier = modifier,

        verticalArrangement = Arrangement.spacedBy(16.dp)

    ) {

        Text(

            text = "Book Information",

            style = MaterialTheme.typography.titleMedium

        )

        BookJourneyTextField(

            value = title,

            label = "Title",

            onValueChange = onTitleChanged,

            modifier = Modifier.fillMaxWidth()

        )

        BookJourneyTextField(

            value = author,

            label = "Author",

            onValueChange = onAuthorChanged,

            modifier = Modifier.fillMaxWidth()

        )

        BookJourneyTextField(

            value = totalPages,

            label = "Total Pages",

            keyboardType = KeyboardType.Number,

            onValueChange = onTotalPagesChanged,

            modifier = Modifier.fillMaxWidth()

        )

    }

}
package com.enkay.bookjourney.feature.library.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.core.design.component.BookJourneyTextField

@Composable
fun BookForm(

    modifier: Modifier = Modifier,

    title: String,

    author: String,

    totalPages: String,

    adjustCurrentPage: Boolean = false,

    currentPage: String = "",

    onTitleChanged: (String) -> Unit,

    onAuthorChanged: (String) -> Unit,

    onTotalPagesChanged: (String) -> Unit,

    onAdjustCurrentPageChanged: (Boolean) -> Unit = {},

    onCurrentPageChanged: (String) -> Unit = {}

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

        Row(

            modifier = Modifier.fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically

        ) {

            Text(

                text = "Adjust Current Page",

                style = MaterialTheme.typography.titleMedium

            )

            Switch(

                checked = adjustCurrentPage,

                onCheckedChange = onAdjustCurrentPageChanged

            )

        }

        if (adjustCurrentPage) {

            BookJourneyTextField(

                value = currentPage,

                label = "Current Page",

                keyboardType = KeyboardType.Number,

                onValueChange = onCurrentPageChanged,

                modifier = Modifier.fillMaxWidth()

            )

        }

    }

}
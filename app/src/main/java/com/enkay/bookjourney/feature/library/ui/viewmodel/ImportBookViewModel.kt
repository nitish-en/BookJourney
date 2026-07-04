package com.enkay.bookjourney.feature.library.ui.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ImportBookViewModel @Inject constructor(

    private val useCases: LibraryUseCases

) : ViewModel() {

    fun importBook(

        context: Context,

        uri: Uri,

        onSuccess: () -> Unit

    ) {

        viewModelScope.launch {

            context.contentResolver.takePersistableUriPermission(

                uri,

                android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION

            )

            useCases.importEpub(

                context,

                uri

            )

            onSuccess()

        }

    }

}
package com.enkay.bookjourney.feature.library.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.core.validation.BookValidationResult
import com.enkay.bookjourney.core.validation.BookValidator
import com.enkay.bookjourney.domain.model.AddBook
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import com.enkay.bookjourney.feature.library.ui.event.AddBookUiEvent
import com.enkay.bookjourney.feature.library.ui.state.AddBookUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddBookViewModel @Inject constructor(

    private val useCases: LibraryUseCases

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(AddBookUiState())

    val uiState =
        _uiState.asStateFlow()

    private val _events =
        MutableSharedFlow<AddBookUiEvent>()

    val events =
        _events.asSharedFlow()

    fun onTitleChanged(value: String) {

        _uiState.value =
            _uiState.value.copy(title = value)

    }

    fun onAuthorChanged(value: String) {

        _uiState.value =
            _uiState.value.copy(author = value)

    }

    fun onTotalPagesChanged(value: String) {

        _uiState.value =
            _uiState.value.copy(totalPages = value)

    }

    fun saveBook() {

        val state = uiState.value

        when (

            val result = BookValidator.validate(

                title = state.title,

                author = state.author,

                totalPages = state.totalPages

            )

        ) {

            is BookValidationResult.Error -> {

                _uiState.value =
                    state.copy(
                        error = result.message
                    )

            }

            BookValidationResult.Success -> {

                viewModelScope.launch {

                    useCases.addBook(

                        AddBook(

                            title = state.title,

                            author = state.author,

                            totalPages =
                                state.totalPages.toInt()

                        )

                    )

                    _events.emit(
                        AddBookUiEvent.BookSaved
                    )

                }

            }

        }

    }

}
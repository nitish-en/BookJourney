package com.enkay.bookjourney.feature.library.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.core.validation.BookValidationResult
import com.enkay.bookjourney.core.validation.BookValidator
import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import com.enkay.bookjourney.feature.library.ui.event.EditBookUiEvent
import com.enkay.bookjourney.feature.library.ui.state.EditBookUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditBookViewModel @Inject constructor(

    private val useCases: LibraryUseCases,

    savedStateHandle: SavedStateHandle

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(EditBookUiState())

    val uiState =
        _uiState.asStateFlow()

    private val _events =
        MutableSharedFlow<EditBookUiEvent>()

    val events =
        _events.asSharedFlow()

    private var originalBook: Book? = null

    init {

        val bookId =

            checkNotNull(

                savedStateHandle.get<Long>("bookId")

            )

        viewModelScope.launch {

            useCases

                .getBook(bookId)

                .collectLatest { book ->

                    if (book == null) {

                        _uiState.value =
                            _uiState.value.copy(

                                isLoading = false,

                                error = "Book not found"

                            )

                        return@collectLatest

                    }

                    originalBook = book

                    _uiState.value =
                        EditBookUiState(

                            bookId = book.id,

                            title = book.title,

                            author = book.author,

                            totalPages = book.totalPages.toString(),

                            isLoading = false

                        )

                }

        }

    }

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

    fun updateBook() {

        val state = _uiState.value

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

                    val oldBook =
                        originalBook ?: return@launch

                    useCases.updateBook(

                        oldBook.copy(

                            title = state.title,

                            author = state.author,

                            totalPages =
                                state.totalPages.toInt()

                        )

                    )

                    _events.emit(

                        EditBookUiEvent.BookUpdated

                    )

                }

            }

        }

    }

    fun deleteBook() {

        viewModelScope.launch {

            originalBook?.let {

                useCases.deleteBook(it)

            }

            _events.emit(

                EditBookUiEvent.BookDeleted

            )

        }

    }

}
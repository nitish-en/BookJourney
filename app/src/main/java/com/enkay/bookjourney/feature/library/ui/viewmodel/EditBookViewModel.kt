package com.enkay.bookjourney.feature.library.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.core.validation.BookValidationResult
import com.enkay.bookjourney.core.validation.BookValidator
import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.model.ReadingStatus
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

                            currentPage = book.currentPage.toString(),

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

                if (state.adjustCurrentPage) {

                    val currentPage =
                        state.currentPage.toIntOrNull()

                    val totalPages =
                        state.totalPages.toInt()

                    if (
                        currentPage == null ||
                        currentPage < 0 ||
                        currentPage > totalPages
                    ) {

                        _uiState.value =
                            state.copy(
                                error = "Current page must be between 0 and total pages."
                            )

                        return

                    }

                }

                _uiState.value = state.copy(error = null)

                viewModelScope.launch {

                    val oldBook =
                        originalBook ?: return@launch

                    val totalPages = state.totalPages.toInt()

                    val currentPage =
                        if (state.adjustCurrentPage) {

                            state.currentPage.toIntOrNull()
                                ?.coerceIn(0, totalPages)
                                ?: oldBook.currentPage

                        } else {

                            oldBook.currentPage

                        }

                    val status =
                        when {

                            currentPage <= 0 ->
                                ReadingStatus.TO_READ

                            currentPage >= totalPages ->
                                ReadingStatus.COMPLETED

                            else ->
                                ReadingStatus.READING

                        }

                    useCases.updateBook(

                        oldBook.copy(

                            title = state.title,

                            author = state.author,

                            totalPages = totalPages,

                            currentPage = currentPage,

                            status = status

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

            originalBook?.let { book ->

                useCases.updateBook(

                    book.copy(

                        status = ReadingStatus.DROPPED,

                        updatedAt = System.currentTimeMillis()

                    )

                )

            }

            _events.emit(

                EditBookUiEvent.BookDeleted

            )

        }

    }

    fun onAdjustCurrentPageChanged(enabled: Boolean) {

        _uiState.value =
            _uiState.value.copy(
                adjustCurrentPage = enabled
            )

    }

    fun onCurrentPageChanged(value: String) {

        _uiState.value =
            _uiState.value.copy(
                currentPage = value
            )

    }

}
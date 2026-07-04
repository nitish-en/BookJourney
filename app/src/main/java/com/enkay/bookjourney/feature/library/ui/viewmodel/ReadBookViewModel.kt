package com.enkay.bookjourney.feature.library.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import com.enkay.bookjourney.feature.library.ui.event.ReadBookUiEvent
import com.enkay.bookjourney.feature.library.ui.state.ReadBookUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.enkay.bookjourney.domain.model.ReadingDirection

@HiltViewModel
class ReadBookViewModel @Inject constructor(

    private val useCases: LibraryUseCases,

    savedStateHandle: SavedStateHandle

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(ReadBookUiState())

    val uiState =
        _uiState.asStateFlow()

    private val _events =
        MutableSharedFlow<ReadBookUiEvent>()

    val events =
        _events.asSharedFlow()

    private val bookId =
        checkNotNull(
            savedStateHandle.get<Long>("bookId")
        )

    init {

        viewModelScope.launch {

            useCases

                .getBook(bookId)

                .collectLatest { book ->

                    if (book == null) return@collectLatest

                    _uiState.value =
                        _uiState.value.copy(

                            book = book,

                            previewPage = book.currentPage

                        )

                }

        }

    }

    fun onPagesChanged(value: String) {

        _uiState.value =
            _uiState.value.copy(
                pagesRead = value,
                error = null
            )

        calculatePreview()

    }

    fun onDirectionChanged(

        direction: ReadingDirection

    ) {

        _uiState.value =
            _uiState.value.copy(
                direction = direction,
                error = null
            )

        calculatePreview()

    }

    private fun calculatePreview() {

        val state = _uiState.value

        val book = state.book ?: return

        val pages =

            state.pagesRead.toIntOrNull()

                ?: 0

        val preview =

            if (

                state.direction == ReadingDirection.FORWARD

            ) {

                (book.currentPage + pages)

                    .coerceAtMost(book.totalPages)

            } else {

                // Revision never changes the current progress
                book.currentPage

            }

        _uiState.value =

            state.copy(

                previewPage = preview

            )

    }

    fun saveReading() {

        val state = _uiState.value

        val book = state.book ?: return

        val pagesRead =

            state.pagesRead.toIntOrNull()

                ?: return

        if (pagesRead <= 0) {
            return
        }


        if (
            state.direction == ReadingDirection.REVISION &&
            pagesRead > book.currentPage
        ) {

            _uiState.value =
                state.copy(
                    error = "You cannot revise more pages than you have already read."
                )

            return
        }

        val startPage =

            if (

                state.direction == ReadingDirection.FORWARD

            ) {

                book.currentPage

            } else {

                (book.currentPage - pagesRead)

                    .coerceAtLeast(1)

            }

        val endPage =

            if (

                state.direction == ReadingDirection.FORWARD

            ) {

                state.previewPage

            } else {

                book.currentPage

            }

        if (pagesRead <= 0) {

            return

        }

        if (

            state.direction == ReadingDirection.REVISION &&
            pagesRead > book.currentPage

        ) {

            _uiState.value =

                state.copy(

                    error = "You cannot revise more pages than you have already read."

                )

            return

        }

        viewModelScope.launch {

            useCases.recordReadingSession(

                session =

                    com.enkay.bookjourney.domain.model.ReadingSession(

                        id = 0,

                        bookId = book.id,

                        startPage = startPage,

                        endPage = endPage,

                        pagesRead = pagesRead,

                        direction = state.direction,

                        createdAt = System.currentTimeMillis()

                    ),

                book = book

            )

            _events.emit(

                ReadBookUiEvent.Success

            )

        }

    }

}
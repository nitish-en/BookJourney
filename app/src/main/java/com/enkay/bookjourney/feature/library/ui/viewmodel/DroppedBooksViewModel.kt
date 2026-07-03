package com.enkay.bookjourney.feature.library.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.model.ReadingStatus
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import com.enkay.bookjourney.feature.library.ui.state.DroppedBooksUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DroppedBooksViewModel @Inject constructor(

    private val useCases: LibraryUseCases

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(DroppedBooksUiState())

    val uiState =
        _uiState.asStateFlow()

    init {

        observeDroppedBooks()

    }

    private fun observeDroppedBooks() {

        viewModelScope.launch {

            useCases.getBooks()

                .collectLatest { books ->

                    _uiState.value =
                        _uiState.value.copy(

                            books = books.filter {

                                it.status == ReadingStatus.DROPPED

                            },

                            isLoading = false,

                            error = null

                        )

                }

        }

    }

    fun restoreBook(book: com.enkay.bookjourney.domain.model.Book) {

        viewModelScope.launch {

            val restoredStatus =

                if (book.currentPage == 0)

                    ReadingStatus.TO_READ

                else

                    ReadingStatus.READING

            useCases.updateBook(

                book.copy(

                    status = restoredStatus

                )

            )

        }

    }

    fun deleteBook(book: com.enkay.bookjourney.domain.model.Book) {

        viewModelScope.launch {

            useCases.deleteBook(book)

        }

    }

}
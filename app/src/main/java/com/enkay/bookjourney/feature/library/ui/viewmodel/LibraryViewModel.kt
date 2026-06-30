package com.enkay.bookjourney.feature.library.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import com.enkay.bookjourney.feature.library.ui.event.LibraryUiEvent
import com.enkay.bookjourney.feature.library.ui.state.LibraryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LibraryViewModel @Inject constructor(

    private val useCases: LibraryUseCases

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(LibraryUiState())

    val uiState =
        _uiState.asStateFlow()

    private val _events =
        MutableSharedFlow<LibraryUiEvent>()

    val events =
        _events.asSharedFlow()

    init {

        observeBooks()

    }

    private fun observeBooks() {

        viewModelScope.launch {

            useCases
                .getBooks()

                .collectLatest { books ->

                    _uiState.value =
                        _uiState.value.copy(

                            books = books,

                            isLoading = false,

                            error = null

                        )

                }

        }

    }

    fun onAddBookClicked() {

        viewModelScope.launch {

            _events.emit(

                LibraryUiEvent.NavigateToAddBook

            )

        }

    }

    fun onBookClicked(bookId: Long) {

        viewModelScope.launch {

            _events.emit(

                LibraryUiEvent.NavigateToBook(bookId)

            )

        }

    }

}
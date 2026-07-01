package com.enkay.bookjourney.feature.library.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.usecase.library.LibraryUseCases
import com.enkay.bookjourney.feature.library.ui.state.BookDetailsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookDetailsViewModel @Inject constructor(
    private val useCases: LibraryUseCases,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(BookDetailsUiState())
    val uiState = _uiState.asStateFlow()

    private val bookId: Long =
        checkNotNull(savedStateHandle.get<Long>("bookId"))

    init {
        loadBook()
        loadHistory()
    }

    private fun loadBook() {
        viewModelScope.launch {
            useCases.getBook(bookId)
                .collectLatest { book ->
                    _uiState.value =
                        _uiState.value.copy(
                            book = book,
                            isLoading = false
                        )
                }
        }
    }

    private fun loadHistory() {
        viewModelScope.launch {
            useCases.getReadingHistory(bookId)
                .collectLatest { history ->
                    _uiState.value =
                        _uiState.value.copy(
                            readingHistory = history
                        )
                }
        }
    }
}
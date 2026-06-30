package com.enkay.bookjourney.feature.library.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.usecase.library.GetBookUseCase
import com.enkay.bookjourney.feature.library.ui.state.BookDetailsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookDetailsViewModel @Inject constructor(
    private val getBookUseCase: GetBookUseCase
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(BookDetailsUiState())

    val uiState =
        _uiState.asStateFlow()

    fun loadBook(bookId: Long) {

        viewModelScope.launch {

            _uiState.value =
                _uiState.value.copy(isLoading = true)

            val book =
                getBookUseCase(bookId)

            _uiState.value =
                _uiState.value.copy(
                    book = book,
                    isLoading = false
                )
        }
    }
}
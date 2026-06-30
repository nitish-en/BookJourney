package com.enkay.bookjourney.feature.library.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.model.Book
import com.enkay.bookjourney.domain.usecase.library.GetBookUseCase
import com.enkay.bookjourney.domain.usecase.library.UpdateBookUseCase
import com.enkay.bookjourney.feature.library.ui.event.EditBookEvent
import com.enkay.bookjourney.feature.library.ui.state.EditBookUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditBookViewModel @Inject constructor(
    private val getBookUseCase: GetBookUseCase,
    private val updateBookUseCase: UpdateBookUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditBookUiState())
    val uiState = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<EditBookEvent>()
    val events = _events.asSharedFlow()

    private var currentBook: Book? = null

    fun loadBook(id: Long) {

        viewModelScope.launch {

            val book = getBookUseCase(id)

            book?.let {

                currentBook = it

                _uiState.value = _uiState.value.copy(
                    title = it.title,
                    author = it.author,
                    totalPages = it.totalPages.toString(),
                    currentPage = it.currentPage.toString()
                )
            }
        }
    }

    fun onTitleChange(value: String) {
        _uiState.value = _uiState.value.copy(title = value)
    }

    fun onAuthorChange(value: String) {
        _uiState.value = _uiState.value.copy(author = value)
    }

    fun onTotalPagesChange(value: String) {
        _uiState.value = _uiState.value.copy(totalPages = value)
    }

    fun onCurrentPageChange(value: String) {
        _uiState.value = _uiState.value.copy(currentPage = value)
    }

    fun updateBook() {

        viewModelScope.launch {

            val book = currentBook ?: return@launch

            val updated = book.copy(
                title = uiState.value.title,
                author = uiState.value.author,
                totalPages = uiState.value.totalPages.toIntOrNull() ?: 0,
                currentPage = uiState.value.currentPage.toIntOrNull() ?: 0,
                updatedAt = System.currentTimeMillis()
            )

            updateBookUseCase(updated)

            _events.emit(EditBookEvent.Success)
        }
    }
}
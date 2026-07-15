package com.enkay.bookjourney.feature.reader.viewmodel


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enkay.bookjourney.domain.model.ReadingDirection
import com.enkay.bookjourney.domain.model.ReadingSession
import com.enkay.bookjourney.domain.repository.ReaderRepository
import com.enkay.bookjourney.domain.usecase.library.GetBookUseCase
import com.enkay.bookjourney.domain.usecase.library.RecordReadingSessionUseCase
import com.enkay.bookjourney.feature.reader.controller.BookJourneyInputListener
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.readium.r2.shared.publication.Publication
import java.io.File
import javax.inject.Inject
import kotlinx.coroutines.flow.first
import org.readium.r2.shared.publication.Locator
import com.enkay.bookjourney.feature.reader.controller.ReaderController
import com.enkay.bookjourney.feature.reader.theme.ReaderTheme
import org.readium.r2.navigator.epub.EpubNavigatorFragment
import org.readium.r2.navigator.epub.EpubPreferences
import org.readium.r2.shared.ExperimentalReadiumApi


@HiltViewModel
class ReaderViewModel @Inject constructor(

    private val repository: ReaderRepository,
    private val getBook: GetBookUseCase,
    private val controller: ReaderController,
    private val recordReadingSession: RecordReadingSessionUseCase

    ) : ViewModel() {

    private val _publication = MutableStateFlow<Publication?>(null)
    val publication = _publication.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()


    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private var currentBookId: Long = -1L

    init {

        controller.setTapListener {

            onReaderTapped()

        }

    }

    fun openBook(bookId: Long) {

        currentBookId = bookId

        viewModelScope.launch {

            _loading.value = true
            _error.value = null

            try {

                val book = getBook(bookId).first()

                if (book == null) {

                    _error.value = "Book not found"
                    return@launch

                }

                val documentUri = book.documentUri

                if (documentUri.isNullOrBlank()) {

                    _error.value = "This book has no EPUB file."
                    return@launch

                }

                val file = File(documentUri)

                if (!file.exists()) {

                    _error.value = "EPUB file not found."
                    return@launch

                }

                val publication = repository.openBook(file)

                _publication.value = publication

                controller.startSession(

                    bookId = book.id,

                    totalPages = book.totalPages,

                    currentPage = book.currentPage

                )

            } catch (e: Exception) {

                _error.value = e.message ?: "Unable to open book."

            } finally {

                _loading.value = false

            }

        }

    }

    fun saveLocator(locator: Locator) {

        viewModelScope.launch {

            repository.saveLocator(

                currentBookId,

                locator

            )

        }

    }

    suspend fun loadLocator(
        bookId: Long
    ): Locator? {

        return repository.loadLocator(bookId)

    }

    @OptIn(ExperimentalReadiumApi::class)
    fun attachNavigator(
        navigator: EpubNavigatorFragment,
        screenWidth: Float
    ) {

        controller.observeLocator { locator ->

            saveLocator(locator)

        }

        controller.attachNavigator(navigator)

        val listener = BookJourneyInputListener(

            onPrevious = {

                navigator.goBackward()

            },

            onCenter = {

                controller.notifyTap()

            },

            onNext = {

                navigator.goForward()

            }

        )

        listener.setScreenWidth(screenWidth)

        navigator.addInputListener(listener)

    }

    fun freezeReadingPosition() {
        controller.freeze()
    }

    fun detachNavigator() {

        controller.detachNavigator()

    }

    suspend fun finishReading() {


        val book = getBook(currentBookId).first()
            ?: return


        val pagesRead = controller.pagesRead()


        if (pagesRead <= 0)
            return

        recordReadingSession(

            ReadingSession(

                id = 0,

                bookId = book.id,

                startPage = book.currentPage - pagesRead,

                endPage = controller.getCurrentPage(),

                pagesRead = pagesRead,

                direction = ReadingDirection.FORWARD,

                createdAt = System.currentTimeMillis()

            ),

            book

        )

    }

    fun totalPages(): Int = controller.totalPages()

    fun initializeCurrentPage(page: Int) {
        controller.initializeCurrentPage(page)
    }

    private val _readerUiState =
        MutableStateFlow(ReaderUiState())

    val readerUiState =
        _readerUiState.asStateFlow()

    fun toggleToolbar() {

        _readerUiState.value =
            _readerUiState.value.copy(

                showToolbar =
                    !_readerUiState.value.showToolbar

            )

    }

    fun showSettings() {

        _readerUiState.value =
            _readerUiState.value.copy(

                showSettings = true

            )

    }

    fun hideSettings() {

        _readerUiState.value =
            _readerUiState.value.copy(

                showSettings = false

            )

    }

    fun updateFontScale(value: Float) {

        _readerUiState.value =
            _readerUiState.value.copy(

                preferences =
                    _readerUiState.value.preferences.copy(

                        fontScale = value

                    )

            )

        applyReaderSettings()
    }

    fun updateTheme(theme: ReaderTheme) {

        _readerUiState.value =
            _readerUiState.value.copy(

                preferences =
                    _readerUiState.value.preferences.copy(

                        theme = theme

                    )

            )

        applyReaderSettings()
    }

    private val _exitRequested =
        MutableStateFlow(false)

    val exitRequested =
        _exitRequested.asStateFlow()

    fun requestExit() {

        _exitRequested.value = true

    }

    fun onReaderTapped() {

        toggleToolbar()

        if (readerUiState.value.showToolbar) {

            viewModelScope.launch {

                kotlinx.coroutines.delay(3000)

                if (readerUiState.value.showToolbar) {

                    toggleToolbar()

                }

            }

        }

    }

    @OptIn(ExperimentalReadiumApi::class)
    fun applyReaderSettings() {

        val state = readerUiState.value.preferences


        controller.submitPreferences(

            EpubPreferences(

                fontSize = state.fontScale.toDouble(),

                lineHeight = state.lineHeight,

                pageMargins = state.margin

            )

        )

    }

}
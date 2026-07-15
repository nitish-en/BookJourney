package com.enkay.bookjourney.feature.reader.controller

import android.util.Log
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import org.readium.r2.navigator.epub.EpubNavigatorFragment
import org.readium.r2.navigator.epub.EpubPreferences
import org.readium.r2.shared.publication.Locator
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.roundToInt

@Singleton
class ReaderController @Inject constructor() {


    private val scope =
        CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private var locatorJob: Job? = null

    private var currentBookId = -1L

    private var totalPages = 0

    private var sessionStartPage = 0

    private var sessionCurrentPage = 0

    private val _navigator =
        MutableStateFlow<EpubNavigatorFragment?>(null)

    val navigator = _navigator.asStateFlow()

    private var locatorCallback:
            (suspend (Locator) -> Unit)? = null

    fun startSession(
        bookId: Long,
        totalPages: Int,
        currentPage: Int
    ) {

        currentBookId = bookId

        this.totalPages = totalPages

        sessionStartPage = currentPage

        sessionCurrentPage = currentPage

        frozen = false

        Log.d(
            "BOOKJOURNEY",
            "Session started. startPage=$sessionStartPage"
        )
    }

    fun attachNavigator(
        navigator: EpubNavigatorFragment
    ) {

        _navigator.value = navigator

        locatorJob?.cancel()

        locatorJob = scope.launch {

            navigator.currentLocator.collectLatest { locator ->
                if (frozen) return@collectLatest

                // 1. Try to get the explicit position provided by the EPUB/Readium
                // If it exists, it's an Int (1-based index).
                val position = locator.locations.position

                val page = if (position != null) {
                    // We have an exact page number!
                    position
                } else {
                    // Fallback to math if position is null
                    val progression = locator.locations.totalProgression ?: return@collectLatest

                    // Correct Formula:
                    // (progression * (totalPages - 1)) maps 0.0 -> 0 and 1.0 -> totalPages-1
                    // Adding 1 at the end converts the 0-based result to a 1-based page number.
                    ((progression * (totalPages - 1)).roundToInt() + 1)
                }

                // 2. Coerce to valid range
                val coercedPage = page.coerceIn(1, totalPages)

                // 3. Robust "Fake Reset" check
                // If we suddenly report page 1 while deep in the book,
                // it's almost certainly a navigation flicker.
                if (coercedPage == 1 && sessionCurrentPage > (totalPages / 2)) {
                    Log.d("BOOKJOURNEY", "Ignoring fake locator reset")
                    return@collectLatest
                }

                sessionCurrentPage = coercedPage
                locatorCallback?.invoke(locator)
            }
        }
    }

    fun detachNavigator() {

        Log.d(
            "BOOKJOURNEY",
            "Detach navigator"
        )

        locatorJob?.cancel()

        locatorJob = null

        _navigator.value = null

        /*
         * DO NOT reset sessionCurrentPage here.
         * We still need it while finishReading() runs.
         */
    }

    fun observeLocator(
        callback: suspend (Locator) -> Unit
    ) {

        locatorCallback = callback
    }

    fun pagesRead(): Int {

        val pages =
            kotlin.math.abs(sessionCurrentPage - sessionStartPage)

        Log.d(
            "BOOKJOURNEY",
            "Start=$sessionStartPage Current=$sessionCurrentPage PagesRead=$pages"
        )

        return pages
    }

    fun getCurrentPage(): Int =
        sessionCurrentPage

    private var frozen = false

    fun freeze() {
        frozen = true
    }

    fun initializeCurrentPage(page: Int) {
        sessionStartPage = page
        sessionCurrentPage = page
    }

    fun totalPages() = totalPages

    private var tapListener: (() -> Unit)? = null

    fun setTapListener(listener: () -> Unit) {

        tapListener = listener

    }

    fun notifyTap() {

        tapListener?.invoke()

    }

    @OptIn(org.readium.r2.shared.ExperimentalReadiumApi::class)
    fun submitPreferences(preferences: EpubPreferences) {

        _navigator.value?.submitPreferences(preferences)

    }

}
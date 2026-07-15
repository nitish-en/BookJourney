package com.enkay.bookjourney.feature.reader.ui

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.addCallback
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.enkay.bookjourney.R
import com.enkay.bookjourney.feature.reader.theme.ReaderTheme
import com.enkay.bookjourney.feature.reader.viewmodel.ReaderViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import org.readium.r2.navigator.epub.EpubNavigatorFactory
import org.readium.r2.navigator.epub.EpubNavigatorFragment
import kotlin.math.roundToInt


@AndroidEntryPoint
class ReaderActivity : AppCompatActivity() {


    private lateinit var paperTexture: ImageView
    private val viewModel by viewModels<ReaderViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_reader)

        paperTexture =
            findViewById(R.id.paperTexture)

        val overlay = findViewById<ComposeView>(R.id.readerOverlay)
        overlay.setContent {

            MaterialTheme {

                ReaderOverlay(viewModel)

            }

        }


        lifecycleScope.launch {

            repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.exitRequested.collect {

                    if (it) {

                        viewModel.freezeReadingPosition()

                        viewModel.finishReading()

                        viewModel.detachNavigator()

                        finish()

                    }

                }

            }

        }

        lifecycleScope.launch {

            repeatOnLifecycle(
                Lifecycle.State.STARTED
            ) {

                viewModel.readerUiState.collect { state ->

                    when (state.preferences.theme) {

                        ReaderTheme.PAPER -> {

                            paperTexture.visibility =
                                View.VISIBLE

                            paperTexture.alpha =
                                0.25f

                        }


                        ReaderTheme.SEPIA,
                        ReaderTheme.DARK -> {

                            paperTexture.visibility =
                                View.GONE

                        }

                    }

                }

            }

        }

        supportActionBar?.hide()

        WindowCompat.setDecorFitsSystemWindows(window, false)

        WindowInsetsControllerCompat(window, window.decorView).apply {

            hide(WindowInsetsCompat.Type.systemBars())

            systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        val bookId = intent.getLongExtra("bookId", -1L)

        if (bookId == -1L) {
            finish()
            return
        }


        lifecycleScope.launch {

            // Open the publication
            viewModel.openBook(bookId)

            // Wait until it is ready
            viewModel.publication.collect { publication ->

                publication ?: return@collect

                if (supportFragmentManager.findFragmentById(R.id.readerContainer) != null)
                    return@collect

                // Load previously saved location
                val initialLocator =
                    viewModel.loadLocator(bookId)

                val navigatorFactory =
                    EpubNavigatorFactory(publication)

                val fragmentFactory =
                    navigatorFactory.createFragmentFactory(
                        initialLocator = initialLocator
                    )

                supportFragmentManager.fragmentFactory =
                    fragmentFactory

                supportFragmentManager.beginTransaction()
                    .replace(
                        R.id.readerContainer,
                        EpubNavigatorFragment::class.java,
                        null
                    )
                    .runOnCommit {

                        val fragment =

                            supportFragmentManager.findFragmentById(
                                R.id.readerContainer
                            ) as? EpubNavigatorFragment

                        if (fragment != null) {

                            val screenWidth =
                                windowManager.currentWindowMetrics.bounds.width().toFloat()

                            viewModel.attachNavigator(
                                navigator = fragment,
                                screenWidth = screenWidth
                            )



                            fragment.view?.setBackgroundColor(
                                android.graphics.Color.parseColor("#F7F2E8")
                            )

                            fragment.currentLocator.value?.let { locator ->

                                val progression = locator.locations.progression ?: 0.0

                                val page = (progression * viewModel.totalPages())
                                    .roundToInt()
                                    .coerceIn(1, viewModel.totalPages())

                                viewModel.initializeCurrentPage(page)
                            }

                        }

                    }
                    .commit()
            }
        }

        onBackPressedDispatcher.addCallback(this) {

            lifecycleScope.launch {

                viewModel.freezeReadingPosition()

                viewModel.finishReading()

                viewModel.detachNavigator()

                finish()
            }

        }
    }



/*    override fun onDestroy() {

        lifecycleScope.launch {

            viewModel.finishReading()

            viewModel.detachNavigator()

        }

        super.onDestroy()

    }*/

}
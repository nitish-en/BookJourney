package com.enkay.bookjourney.feature.reader.ui

import android.os.Bundle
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
import com.enkay.bookjourney.feature.reader.viewmodel.ReaderViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import org.readium.r2.navigator.epub.EpubNavigatorFactory
import org.readium.r2.navigator.epub.EpubNavigatorFragment


@AndroidEntryPoint
class ReaderActivity : AppCompatActivity() {

    private val viewModel by viewModels<ReaderViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_reader)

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

                @OptIn(org.readium.r2.shared.ExperimentalReadiumApi::class)
                val navigatorFactory =
                    EpubNavigatorFactory(
                        publication,
                        EpubNavigatorFactory.Configuration(
                            defaults = org.readium.r2.navigator.epub.EpubDefaults(
                                fontSize = 1.0,
                                lineHeight = 1.7,
                                pageMargins = 20.0,
                                publisherStyles = false
                            )
                        )
                    )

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
                                    .toInt()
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
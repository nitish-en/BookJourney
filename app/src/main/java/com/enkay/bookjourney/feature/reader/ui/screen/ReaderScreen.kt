package com.enkay.bookjourney.feature.reader.ui.screen
/*
import android.view.View
import androidx.activity.compose.BackHandler
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentContainerView
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.feature.reader.viewmodel.ReaderViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.readium.r2.navigator.epub.EpubNavigatorFactory
import org.readium.r2.navigator.epub.EpubNavigatorFragment
import org.readium.r2.shared.publication.Locator

@Composable
fun ReaderScreen(

    bookId: Long,

    onBack: () -> Unit

) {

    val viewModel: ReaderViewModel = hiltViewModel()

    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()
    val publication by viewModel.publication.collectAsState()

    var initialLocator by remember {

        mutableStateOf<Locator?>(null)

    }

    LaunchedEffect(bookId) {

        viewModel.openBook(bookId)

        initialLocator =

            viewModel.loadLocator(bookId)

    }

    Box(

        modifier = Modifier.fillMaxSize(),

        contentAlignment = Alignment.Center

    ) {

        when {

            loading -> {

                CircularProgressIndicator()

            }

            error != null -> {

                Text(error!!)

            }

            publication != null -> {

                AndroidView(

                    modifier = Modifier.fillMaxSize(),

                    factory = { context ->

                        FragmentContainerView(context).apply {

                            id = View.generateViewId()

                        }

                    },

                    update = { container ->

                        val activity =
                            container.context as AppCompatActivity

                        val fm =
                            activity.supportFragmentManager

                        if (

                            publication != null &&

                            fm.findFragmentById(container.id) == null

                        ) {

                            val publication =
                                publication ?: return@AndroidView

                            val locator =
                                runBlocking {

                                    viewModel.loadLocator(bookId)

                                }

                            val factory =
                                EpubNavigatorFactory(publication)

                            val fragmentFactory =
                                factory.createFragmentFactory(
                                    initialLocator = initialLocator
                                )

                            fm.fragmentFactory =
                                fragmentFactory

                            fm.beginTransaction()

                                .replace(
                                    container.id,
                                    EpubNavigatorFragment::class.java,
                                    null
                                )

                                .runOnCommit {

                                    val fragment =
                                        fm.findFragmentById(container.id)
                                                as EpubNavigatorFragment

                                    viewModel.attachNavigator(fragment)

                                }

                                .commit()

                        }

                    }

                )

            }

        }

    }

    val scope = rememberCoroutineScope()

    BackHandler {

        scope.launch {

            viewModel.freezeReadingPosition()

            viewModel.finishReading()

            viewModel.detachNavigator()

            onBack()

        }

    }

}*/

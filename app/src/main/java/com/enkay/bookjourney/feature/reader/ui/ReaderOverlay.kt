package com.enkay.bookjourney.feature.reader.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.enkay.bookjourney.feature.reader.component.ReaderSettingsBottomSheet
import com.enkay.bookjourney.feature.reader.component.ReaderTopBar
import com.enkay.bookjourney.feature.reader.viewmodel.ReaderViewModel

@Composable
fun ReaderOverlay(

    viewModel: ReaderViewModel

) {

    val uiState by

    viewModel.readerUiState.collectAsStateWithLifecycle()

    Box(

        Modifier.fillMaxSize()

    ) {

        AnimatedVisibility(

            visible = uiState.showToolbar,

            enter = fadeIn(),

            exit = fadeOut()

        ) {

            ReaderTopBar(

                title = "Reading",

                onBack = {

                    viewModel.requestExit()

                },

                onSettings = {

                    viewModel.showSettings()

                }

            )

        }

        if (uiState.showSettings) {

            ReaderSettingsBottomSheet(

                fontScale = uiState.preferences.fontScale,

                currentTheme = uiState.preferences.theme,

                onFontScaleChanged = {

                    viewModel.updateFontScale(it)

                },

                onThemeSelected = {

                    viewModel.updateTheme(it)

                },

                onDismiss = {

                    viewModel.hideSettings()

                }

            )

        }

    }

}
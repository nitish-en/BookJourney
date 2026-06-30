package com.enkay.bookjourney.feature.splash.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.feature.splash.ui.event.SplashUiEvent
import com.enkay.bookjourney.feature.splash.ui.viewmodel.SplashViewModel

@Composable
fun SplashScreen(

    onNavigateToLogin: () -> Unit,

    onNavigateToDashboard: () -> Unit

) {

    val viewModel: SplashViewModel = hiltViewModel()

    LaunchedEffect(Unit) {

        viewModel.startSplash()

    }

    LaunchedEffect(Unit) {

        viewModel.events.collect { event ->

            when (event) {

                SplashUiEvent.NavigateToLogin -> {

                    onNavigateToLogin()

                }

                SplashUiEvent.NavigateToDashboard -> {

                    onNavigateToDashboard()

                }

            }

        }

    }

    Column(

        modifier = Modifier.fillMaxSize(),

        verticalArrangement = Arrangement.spacedBy(
            16.dp,
            Alignment.CenterVertically
        ),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Icon(

            imageVector = Icons.AutoMirrored.Rounded.MenuBook,

            contentDescription = null,

            tint = MaterialTheme.colorScheme.primary

        )

        Text(

            text = "BookJourney",

            style = MaterialTheme.typography.headlineMedium

        )

        Text(

            text = "Read • Reflect • Grow"

        )

        CircularProgressIndicator()

    }

}
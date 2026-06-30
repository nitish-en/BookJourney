package com.enkay.bookjourney.feature.settings.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.feature.settings.ui.event.SettingsUiEvent
import com.enkay.bookjourney.feature.settings.ui.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(

    onLogout: () -> Unit

) {

    val viewModel: SettingsViewModel =
        hiltViewModel()

    LaunchedEffect(Unit) {

        viewModel.events.collect { event ->

            when (event) {

                SettingsUiEvent.LogoutSuccess -> {
                    onLogout()
                }
            }
        }
    }

    Scaffold {

            padding ->

        Column(

            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize(),

            verticalArrangement = Arrangement.Center,

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Text(

                text = "Settings",

                style =
                    MaterialTheme.typography.headlineMedium

            )

            Button(

                onClick = {

                    viewModel.logout()

                }

            ) {

                Text("Logout")

            }

        }

    }

}
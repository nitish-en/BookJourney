package com.enkay.bookjourney.feature.authentication.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.core.design.component.BookJourneyTextField
import com.enkay.bookjourney.feature.authentication.ui.event.RegisterUiEvent
import com.enkay.bookjourney.feature.authentication.ui.viewmodel.RegisterViewModel

@Composable
fun RegisterScreen(
    onRegistrationSuccess: () -> Unit,
    onBackToLogin: () -> Unit
) {

    val viewModel: RegisterViewModel = hiltViewModel()

    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {

        viewModel.events.collect { event ->

            when (event) {

                RegisterUiEvent.RegistrationSuccess -> {
                    onRegistrationSuccess()
                }

            }

        }

    }

    Scaffold { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "📚",
                style = MaterialTheme.typography.displayMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "BookJourney",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Build a Better You",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(40.dp))

            BookJourneyTextField(
                value = uiState.fullName,
                label = "Full Name",
                onValueChange = viewModel::onFullNameChanged
            )

            Spacer(modifier = Modifier.height(12.dp))

            BookJourneyTextField(
                value = uiState.username,
                label = "Username",
                onValueChange = viewModel::onUsernameChanged
            )

            Spacer(modifier = Modifier.height(12.dp))

            BookJourneyTextField(
                value = uiState.password,
                label = "Password",
                onValueChange = viewModel::onPasswordChanged
            )

            Spacer(modifier = Modifier.height(12.dp))

            BookJourneyTextField(
                value = uiState.confirmPassword,
                label = "Confirm Password",
                onValueChange = viewModel::onConfirmPasswordChanged
            )

            Spacer(modifier = Modifier.height(16.dp))

            uiState.error?.let {

                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            Button(
                onClick = {
                    viewModel.register()
                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Create Account")

            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(
                onClick = {
                    onBackToLogin()
                }
            ) {

                Text("Already have an account? Login")

            }

        }

    }

}
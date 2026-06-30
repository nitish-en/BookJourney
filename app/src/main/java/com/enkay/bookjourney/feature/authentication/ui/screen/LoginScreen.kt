package com.enkay.bookjourney.feature.authentication.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.enkay.bookjourney.core.design.component.AuthenticationHeader
import com.enkay.bookjourney.core.design.component.BookJourneyTextField
import com.enkay.bookjourney.feature.authentication.ui.event.LoginUiEvent
import com.enkay.bookjourney.feature.authentication.ui.viewmodel.LoginViewModel

@Composable
fun LoginScreen(

    onLoginSuccess: () -> Unit,

    onRegisterClick: () -> Unit,

    viewModel: LoginViewModel = hiltViewModel()

){
    val uiState by viewModel.uiState.collectAsState()
    LaunchedEffect(Unit) {

        viewModel.events.collect { event ->

            when (event) {

                LoginUiEvent.LoginSuccess -> {

                    onLoginSuccess()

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

            AuthenticationHeader()

            BookJourneyTextField(

                value = uiState.username,

                label = "Username",

                onValueChange = {

                    viewModel.onUsernameChanged(it)

                }

            )

            Spacer(modifier = Modifier.height(16.dp))

            BookJourneyTextField(

                value = uiState.password,

                label = "Password",

                isPassword = true,

                onValueChange = {

                    viewModel.onPasswordChanged(it)

                }

            )

            uiState.error?.let {

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(

                    text = it,

                    color = MaterialTheme.colorScheme.error

                )

            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(

                onClick = {

                    viewModel.login()

                },

                enabled = !uiState.isLoading,

                modifier = Modifier.fillMaxWidth()

            ) {

                if (uiState.isLoading) {

                    CircularProgressIndicator()

                } else {

                    Text("Login")

                }

            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(

                onClick = onRegisterClick

            ) {

                Text("Create a new account")

            }

        }

    }

}
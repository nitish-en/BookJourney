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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.core.design.component.BookJourneyTextField

@Composable
fun LoginScreen(

    username: String = "",

    password: String = "",

    onUsernameChange: (String) -> Unit = {},

    onPasswordChange: (String) -> Unit = {},

    onLoginClick: () -> Unit = {},

    onRegisterClick: () -> Unit = {}

) {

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
                text = "Continue Your Reading Journey",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(40.dp))

            BookJourneyTextField(

                value = username,

                label = "Username",

                modifier = Modifier.fillMaxWidth(),

                onValueChange = onUsernameChange

            )

            Spacer(modifier = Modifier.height(16.dp))

            BookJourneyTextField(

                value = password,

                label = "Password",

                modifier = Modifier.fillMaxWidth(),

                onValueChange = onPasswordChange,

                isPassword = true

            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(

                modifier = Modifier.fillMaxWidth(),

                onClick = onLoginClick

            ) {

                Text("Login")

            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(

                onClick = onRegisterClick

            ) {

                Text("Create Account")

            }

        }

    }

}
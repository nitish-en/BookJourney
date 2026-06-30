package com.enkay.bookjourney.feature.dashboard.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.enkay.bookjourney.core.design.component.FeatureCard
import com.enkay.bookjourney.feature.dashboard.ui.viewmodel.DashboardViewModel
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(

    onLibraryClick: () -> Unit,

    onContinueReadingClick: () -> Unit = {},

    onJournalClick: () -> Unit = {},

    onStatisticsClick: () -> Unit = {},

    onSettingsClick: () -> Unit

) {

    val viewModel: DashboardViewModel =
        hiltViewModel()

    val uiState by
    viewModel.uiState.collectAsState()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Dashboard")
                },

                actions = {

                    IconButton(
                        onClick = onSettingsClick
                    ) {

                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = "Settings"
                        )
                    }
                }
            )
        }

    ) { it ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(24.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)

        ) {

            Text(

                text = uiState.greeting,

                style =
                    MaterialTheme.typography.headlineMedium

            )

            if (uiState.fullName.isNotBlank()) {

                Text(

                    text = uiState.fullName,

                    style =
                        MaterialTheme.typography.headlineSmall,

                    color =
                        MaterialTheme.colorScheme.primary

                )

            }

            Text(

                text = "Continue your reading journey.",

                style =
                    MaterialTheme.typography.bodyLarge

            )

            Spacer(
                Modifier.height(8.dp)
            )

            FeatureCard(

                title = "My Library",

                subtitle = "View and manage your books",

                icon = Icons.AutoMirrored.Rounded.MenuBook,

                onClick = onLibraryClick

            )

            FeatureCard(

                title = "Continue Reading",

                subtitle = uiState.continueReadingText,

                icon = Icons.Rounded.Book,

                onClick = onContinueReadingClick

            )

            FeatureCard(

                title = "Journal",

                subtitle = "Write today's reflection",

                icon = Icons.Rounded.EditNote,

                onClick = onJournalClick

            )

            FeatureCard(

                title = "Statistics",

                subtitle = "Reading insights",

                icon = Icons.Rounded.BarChart,

                onClick = onStatisticsClick

            )

        }

    }

}
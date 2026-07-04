package com.enkay.bookjourney.feature.library.ui.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.platform.LocalContext
import com.enkay.bookjourney.feature.library.ui.viewmodel.ImportBookViewModel



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImportBookScreen(

    onBack: () -> Unit,

    onEpubSelected: (Uri) -> Unit

) {

    val context = LocalContext.current

    val viewModel: ImportBookViewModel = hiltViewModel()

    var selectedFileName by remember { mutableStateOf<String?>(null) }

    // 🎯 File picker launcher
    val epubPickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.OpenDocument()
        ) { uri ->

            if (uri != null) {
                viewModel.importBook(

                    context,

                    uri

                ) {

                    onEpubSelected(uri)

                }
                selectedFileName = uri.toString()
            }

        }

    Scaffold(

        topBar = {

            TopAppBar(

                title = { Text("Import Book") },

                navigationIcon = {

                    IconButton(onClick = onBack) {

                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )

                    }

                }

            )

        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {

            Text(
                text = "Import your EPUB file",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(

                onClick = {

                    // 📂 Open EPUB picker
                    epubPickerLauncher.launch(
                        arrayOf("application/epub+zip")
                    )

                }

            ) {

                Text("Select EPUB File")

            }

            Spacer(modifier = Modifier.height(20.dp))

            if (selectedFileName != null) {

                Text(
                    text = "Selected: $selectedFileName",
                    style = MaterialTheme.typography.bodySmall
                )

            }

        }

    }

}
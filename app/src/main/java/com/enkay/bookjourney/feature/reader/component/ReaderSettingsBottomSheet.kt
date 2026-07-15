package com.enkay.bookjourney.feature.reader.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.enkay.bookjourney.feature.reader.theme.ReaderTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderSettingsBottomSheet(

    fontScale: Float,

    currentTheme: ReaderTheme,

    onFontScaleChanged: (Float) -> Unit,

    onThemeSelected: (ReaderTheme) -> Unit,

    onDismiss: () -> Unit

) {

    ModalBottomSheet(

        onDismissRequest = onDismiss

    ) {

        Column(

            Modifier
                .fillMaxWidth()
                .padding(24.dp),

            verticalArrangement = Arrangement.spacedBy(20.dp)

        ) {

            Text(

                "Reading Settings",

                style = MaterialTheme.typography.headlineSmall

            )

            HorizontalDivider()

            Text("Font Size")

            Slider(

                value = fontScale,

                onValueChange = onFontScaleChanged,

                valueRange = 0.8f..2.0f

            )

            Text("${(fontScale * 100).toInt()}%")

            HorizontalDivider()

            Text("Theme")

            ReaderTheme.entries.forEach { theme ->

                Row(

                    Modifier
                        .fillMaxWidth()
                        .selectable(

                            selected = theme == currentTheme,

                            onClick = {

                                onThemeSelected(theme)

                            }

                        )
                        .padding(vertical = 10.dp),

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    RadioButton(

                        selected = theme == currentTheme,

                        onClick = {

                            onThemeSelected(theme)

                        }

                    )

                    Spacer(Modifier.width(12.dp))

                    Text(theme.name.lowercase().replaceFirstChar { it.uppercase() })

                }

            }

        }

    }

}
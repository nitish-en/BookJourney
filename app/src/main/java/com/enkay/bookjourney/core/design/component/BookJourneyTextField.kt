package com.enkay.bookjourney.core.design.component

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.Modifier

@Composable
fun BookJourneyTextField(

    value: String,

    label: String,

    onValueChange: (String) -> Unit,

    modifier: Modifier = Modifier,

    isPassword: Boolean = false,

    errorMessage: String? = null,

    keyboardType: KeyboardType = KeyboardType.Text

) {

    var passwordVisible by remember {
        mutableStateOf(false)
    }

    OutlinedTextField(

        value = value,

        onValueChange = onValueChange,

        modifier = modifier,

        label = {
            Text(label)
        },

        singleLine = true,

        isError = errorMessage != null,

        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),

        visualTransformation =

            if (isPassword && !passwordVisible)

                PasswordVisualTransformation()

            else

                VisualTransformation.None,

        trailingIcon = {

            if (isPassword) {

                IconButton(

                    onClick = {

                        passwordVisible = !passwordVisible

                    }

                ) {

                    Icon(

                        imageVector =

                            if (passwordVisible)

                                Icons.Default.Visibility

                            else

                                Icons.Default.VisibilityOff,

                        contentDescription = null

                    )

                }

            }

        }

    )

    if (errorMessage != null) {

        Text(
            text = errorMessage
        )

    }

}
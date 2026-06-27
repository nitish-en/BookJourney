package com.enkay.bookjourney

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.enkay.bookjourney.core.design.theme.BookJourneyTheme
import com.enkay.bookjourney.core.navigation.BookJourneyNavGraph

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BookJourneyTheme {
                BookJourneyNavGraph()
            }
        }
    }
}
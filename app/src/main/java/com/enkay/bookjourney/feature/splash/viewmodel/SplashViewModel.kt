package com.enkay.bookjourney.feature.splash.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SplashViewModel : ViewModel() {

    private val _isLoadingComplete = MutableStateFlow(false)

    val isLoadingComplete: StateFlow<Boolean> =
        _isLoadingComplete.asStateFlow()

    suspend fun finishLoading() {
        delay(2000)
        _isLoadingComplete.value = true
    }
}
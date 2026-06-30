package com.enkay.bookjourney.feature.library.ui.event

sealed class EditBookEvent {
    object Success : EditBookEvent()
}
package com.enkay.bookjourney.domain.usecase.authentication

import com.enkay.bookjourney.data.datastore.SessionManager
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val sessionManager: SessionManager
) {

    suspend operator fun invoke() {
        sessionManager.clearSession()
    }
}
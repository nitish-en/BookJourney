package com.enkay.bookjourney.core.validation

object LoginValidator {

    fun validate(
        username: String,
        password: String
    ): LoginValidationResult {

        if (username.isBlank()) {
            return LoginValidationResult.Error(
                "Username cannot be empty."
            )
        }

        if (password.isBlank()) {
            return LoginValidationResult.Error(
                "Password cannot be empty."
            )
        }

        return LoginValidationResult.Success
    }
}
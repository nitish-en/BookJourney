package com.enkay.bookjourney.core.validation

object RegistrationValidator {

    fun validate(
        fullName: String,
        username: String,
        password: String,
        confirmPassword: String
    ): RegistrationValidationResult {

        if (fullName.isBlank()) {
            return RegistrationValidationResult.Error(
                "Please enter your full name."
            )
        }

        if (username.isBlank()) {
            return RegistrationValidationResult.Error(
                "Please enter a username."
            )
        }

        if (username.length < 4) {
            return RegistrationValidationResult.Error(
                "Username must contain at least 4 characters."
            )
        }

        if (password.isBlank()) {
            return RegistrationValidationResult.Error(
                "Please enter a password."
            )
        }

        if (password.length < 6) {
            return RegistrationValidationResult.Error(
                "Password must contain at least 6 characters."
            )
        }

        if (confirmPassword.isBlank()) {
            return RegistrationValidationResult.Error(
                "Please confirm your password."
            )
        }

        if (password != confirmPassword) {
            return RegistrationValidationResult.Error(
                "Passwords do not match."
            )
        }

        return RegistrationValidationResult.Success
    }
}
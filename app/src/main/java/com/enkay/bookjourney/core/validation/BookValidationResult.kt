package com.enkay.bookjourney.core.validation

sealed interface BookValidationResult {

    data object Success : BookValidationResult

    data class Error(

        val message: String

    ) : BookValidationResult

}
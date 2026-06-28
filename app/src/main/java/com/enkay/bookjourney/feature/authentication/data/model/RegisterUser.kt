package com.enkay.bookjourney.feature.authentication.data.model

data class RegisterUser(

    val fullName: String,

    val username: String,

    val password: String,

    val confirmPassword: String

)
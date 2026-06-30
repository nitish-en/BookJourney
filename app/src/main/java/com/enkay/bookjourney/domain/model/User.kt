package com.enkay.bookjourney.domain.model

data class User(

    val id: Long,

    val fullName: String,

    val username: String,

    val passwordHash: String

)
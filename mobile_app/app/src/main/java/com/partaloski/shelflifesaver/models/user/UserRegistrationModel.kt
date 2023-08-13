package com.partaloski.shelflifesaver.models.user

data class UserRegistrationModel(
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val password: String
)

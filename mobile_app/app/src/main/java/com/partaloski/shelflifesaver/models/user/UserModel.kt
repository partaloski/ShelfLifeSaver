package com.partaloski.shelflifesaver.models.user

import java.util.*

data class UserModel(
    val id: UUID,
    val username: String,
    val email: String,
    val firstName: String,
    val lastName: String
)

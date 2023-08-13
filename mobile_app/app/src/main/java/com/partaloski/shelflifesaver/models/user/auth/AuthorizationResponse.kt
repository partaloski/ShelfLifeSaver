package com.partaloski.shelflifesaver.models.user.auth

data class AuthorizationResponse(
    val accessToken: String,
    val refreshToken: String
)

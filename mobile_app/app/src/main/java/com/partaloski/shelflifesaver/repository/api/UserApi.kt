package com.partaloski.shelflifesaver.repository.api

import com.partaloski.shelflifesaver.models.user.auth.UserLoginModel
import com.partaloski.shelflifesaver.models.user.UserModel
import com.partaloski.shelflifesaver.models.user.UserRegistrationModel
import com.partaloski.shelflifesaver.models.user.auth.AuthorizationResponse
import com.partaloski.shelflifesaver.models.user.auth.TokenRefreshRequestModel
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.USER_DATA_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.USER_LOGIN_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.USER_REFRESH_TOKEN_PATH
import com.partaloski.shelflifesaver.utils.containers.ApiConstants.Companion.USER_REGISTER_PATH
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import java.util.*

interface UserApi {
    @GET(USER_DATA_PATH)
    fun getUserData(): Call<UserModel>

    @POST(USER_REGISTER_PATH)
    fun register(@Body registrationModel: UserRegistrationModel): Call<UUID>

    @POST(USER_LOGIN_PATH)
    fun login(@Body loginModel: UserLoginModel): Call<AuthorizationResponse>

    @POST(USER_REFRESH_TOKEN_PATH)
    fun refreshToken(@Body refreshTokenModel: TokenRefreshRequestModel): Call<AuthorizationResponse>
}
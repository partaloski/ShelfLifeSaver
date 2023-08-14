package com.partaloski.shelflifesaver.repository.api.client

import com.partaloski.shelflifesaver.repository.api.UserApi
import com.partaloski.shelflifesaver.repository.api.interceptors.AuthorizationInterceptor
import com.partaloski.shelflifesaver.utils.containers.Constants
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class UserApiClient {
    companion object{
        fun getInstance(requireAuthorization: Boolean): UserApi{
            val gson = GsonBuilder()
                .setLenient()
                .create()

            val okHttpClientBuilder = OkHttpClient.Builder()
                .connectTimeout(90, TimeUnit.SECONDS)
                .readTimeout(10, TimeUnit.SECONDS)
                .writeTimeout(10, TimeUnit.SECONDS)

            if(requireAuthorization){
                okHttpClientBuilder.addInterceptor(AuthorizationInterceptor.getInterceptor())
            }

            val okHttpClient: OkHttpClient = okHttpClientBuilder.build()

            return Retrofit.Builder()
                .baseUrl(Constants.USER_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()
                .create(UserApi::class.java)
        }
    }
}
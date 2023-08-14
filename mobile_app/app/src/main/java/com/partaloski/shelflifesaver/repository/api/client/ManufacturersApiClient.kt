package com.partaloski.shelflifesaver.repository.api.client

import com.partaloski.shelflifesaver.repository.api.ManufacturersApi
import com.partaloski.shelflifesaver.repository.api.interceptors.AuthorizationInterceptor
import com.partaloski.shelflifesaver.utils.containers.Constants
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class ManufacturersApiClient {
    companion object{
        fun getInstance(): ManufacturersApi{
            val gson = GsonBuilder()
                .setLenient()
                .create()

            val okHttpClient = OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(10, TimeUnit.SECONDS)
                .writeTimeout(10, TimeUnit.SECONDS)
                .addInterceptor(AuthorizationInterceptor.getInterceptor())
                .build()

            return Retrofit.Builder()
                .baseUrl(Constants.MANUFACTURERS_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()
                .create(ManufacturersApi::class.java)
        }
    }
}
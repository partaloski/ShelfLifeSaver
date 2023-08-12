package com.example.shelflifesaver.api.client

import com.example.shelflifesaver.api.ProductsApi
import com.example.shelflifesaver.api.interceptors.AuthorizationInterceptor
import com.example.shelflifesaver.utils.containers.Constants
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class ProductsApiClient {
    companion object{
        fun getInstance(): ProductsApi{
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
                .baseUrl(Constants.PRODUCTS_URL)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()
                .create(ProductsApi::class.java)
        }
    }
}
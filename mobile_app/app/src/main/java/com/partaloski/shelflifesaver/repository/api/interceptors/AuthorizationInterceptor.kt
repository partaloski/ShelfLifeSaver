package com.partaloski.shelflifesaver.repository.api.interceptors

import com.partaloski.shelflifesaver.utils.context.AuthorizationContext
import com.partaloski.shelflifesaver.utils.containers.Constants.Companion.AUTHORIZATION_HEADER
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

class AuthorizationInterceptor : Interceptor {
    companion object {
        fun getInterceptor(): Interceptor {
            return AuthorizationInterceptor()
        }
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest: Request = chain.request()!!

        val accessToken = AuthorizationContext.getAccessToken();

        val request: Request = originalRequest.newBuilder()
            .header(AUTHORIZATION_HEADER, accessToken)
            .build()

        return chain.proceed(request)
    }
}
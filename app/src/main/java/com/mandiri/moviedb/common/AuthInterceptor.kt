package com.mandiri.moviedb.common

import com.mandiri.moviedb.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val newRequest = originalRequest.newBuilder()
            .header("Authorization", "Bearer ${BuildConfig.THEMOVIEDB_TOKEN}")
            .header("Accept", "application/json")
            .build()
        return chain.proceed(newRequest)
    }
}

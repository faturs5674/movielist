package com.fatur.sinemalist.data.remote

import com.fatur.sinemalist.BuildConfig
import com.fatur.sinemalist.data.remote.api.TmdbApi
import com.google.gson.internal.GsonBuildConfig
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient{

    private const val BASE_URL ="https://api.themoviedb.org/3/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
        redactHeader("Authorization")
    }

    private val okHttpClient = OkHttpClient.Builder().addInterceptor{chain ->
        val request = chain.request().newBuilder().addHeader("Authorization","Bearer ${BuildConfig.TMDB_ACCESS_TOKEN}")
            .addHeader("accept","application/json").build()
        chain.proceed(request)
    }.addInterceptor(loggingInterceptor).build()

    val api:TmdbApi = Retrofit.Builder().baseUrl(BASE_URL).client(okHttpClient).addConverterFactory(GsonConverterFactory.create()).build().create(TmdbApi::class.java)
}
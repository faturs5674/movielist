package com.fatur.sinemalist.data.remote.api

import com.fatur.sinemalist.data.remote.dto.GenreResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface TmdbApi{

    @GET("genre/movie/list")
    suspend fun getMovieGenres(
        @Query("language") language:String = "en-US"
    ): GenreResponse
}
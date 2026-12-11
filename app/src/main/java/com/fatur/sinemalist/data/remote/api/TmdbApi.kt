package com.fatur.sinemalist.data.remote.api

import com.fatur.sinemalist.data.remote.dto.GenreResponse
import com.fatur.sinemalist.data.remote.dto.MovieDetailDto
import com.fatur.sinemalist.data.remote.dto.MovieResponse
import com.fatur.sinemalist.data.remote.dto.ReviewResponse
import com.fatur.sinemalist.data.remote.dto.VideoResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApi{

    @GET("genre/movie/list")
    suspend fun getMovieGenres(
        @Query("language") language:String = "en-US"
    ): GenreResponse

    @GET("discover/movie")
    suspend fun getMoviesByGenre(
        @Query("with_genres") genreId:Int,
        @Query("page") page:Int = 1,
        @Query("language") language: String ="en-US"
    ): MovieResponse

    @GET("movie/{movie_id}")
    suspend fun getMovieDetail(
        @Path("movie_id")movieId:Int,
        @Query("language") language: String ="en-US"
    ):MovieDetailDto

    @GET("movie/{movie_id}/videos")
    suspend fun getMovieVideos(
        @Path("movie_id") movieId:Int,
        @Query("language") language: String ="en-US"
    ):VideoResponse

    @GET("movie/{movie_id}/reviews")
    suspend fun getMovieReviews(
        @Path("movie_id") movieId:Int,
        @Query("page") page:Int = 1,
        @Query("language") language:String ="en-US"
    ):ReviewResponse
}
package com.fatur.sinemalist.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MovieDetailDto(
    val id:Int,
    val title:String,
    val overview: String,

    @SerializedName("poster_path")
    val posterPath: String?,

    @SerializedName("backdrop_path")
    val backdropPath: String?,

    @SerializedName("vote_average")
    val voteAverage: Double,

    @SerializedName("release_date")
    val releaseDate: String?,

    val runtime: Int?,

    val genres: List<GenreDto>
)
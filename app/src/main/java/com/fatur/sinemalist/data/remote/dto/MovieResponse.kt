package com.fatur.sinemalist.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MovieResponse (
    val page:Int,

    @SerializedName("results")
    val results:List<MovieDto>,

    @SerializedName("total_pages")
    val total_pages:Int,

    @SerializedName("total_results")
    val total_results:Int
)

data class MovieDto(
    val id:Int,
    val title:String,
    val overview:String,

    @SerializedName("poster_path")
    val post_path:String?,

    @SerializedName("vote_average")
    val vote_average:Double,

    @SerializedName("release_date")
    val release_date:String?
)
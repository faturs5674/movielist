package com.fatur.sinemalist.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ReviewResponse (
    val page:Int,
    val results: List<ReviewDto>,

    @SerializedName("total_pages")
    val totalPages:Int,

    @SerializedName("total_results")
    val totalResults:Int
)

data class ReviewDto (
    val id:String,
    val author:String,
    val content:String,
    @SerializedName("created_at")
     val createdAt:String

    )

package com.fatur.sinemalist.data.remote.dto

import com.google.gson.annotations.SerializedName

class GenreResponse(

    @SerializedName("genres")
    val genres:List<GenreDto>
)

data class GenreDto(
    @SerializedName("id")
    val id:Int,

    @SerializedName("name")
    val name:String
)
package com.fatur.sinemalist.data.remote.dto

data class VideoResponse(
    val results:List<VideoDto>
)

data class VideoDto(
    val id: String,
    val key: String,
    val name: String,
    val site: String,
    val type: String,
    val official: Boolean
)
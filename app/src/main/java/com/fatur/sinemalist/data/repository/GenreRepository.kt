package com.fatur.sinemalist.data.repository

import com.fatur.sinemalist.data.model.Genre
import com.fatur.sinemalist.data.remote.api.TmdbApi

class GenreRepository (private val api:TmdbApi){
    suspend fun getGenres():List<Genre>{
        val response = api.getMovieGenres()

        return response.genres.map {
            dto-> Genre(id = dto.id,name=dto.name)
        }
    }
}
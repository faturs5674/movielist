package com.fatur.sinemalist.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.fatur.sinemalist.data.model.Movie
import com.fatur.sinemalist.data.remote.api.TmdbApi
import com.fatur.sinemalist.data.remote.paging.MoviePagingSource
import kotlinx.coroutines.flow.Flow

class MovieRepository (
    private val api:TmdbApi
){
     fun getMoviesByGenre(
        genreId:Int,
    ):Flow<PagingData<Movie>>{

        return  Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            )
        ,pagingSourceFactory ={
            MoviePagingSource(
                api =api,
                genreId =genreId
            )
        }).flow
    }
}
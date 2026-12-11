package com.fatur.sinemalist.presentation.movie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.fatur.sinemalist.data.repository.MovieRepository

class MovieViewModel (
    repository: MovieRepository,
    genreId:Int
):ViewModel(){
    val movies = repository.getMoviesByGenre(genreId).cachedIn(viewModelScope)
}
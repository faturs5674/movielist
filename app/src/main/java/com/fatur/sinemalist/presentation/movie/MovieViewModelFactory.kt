package com.fatur.sinemalist.presentation.movie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fatur.sinemalist.data.repository.MovieRepository

class MovieViewModelFactory(
    private val repository: MovieRepository,
    private val genreId: Int
):ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MovieViewModel::class.java)){
            return MovieViewModel(
                repository =repository,
                genreId =genreId
            ) as T
        }
        throw  IllegalArgumentException("Unknown ViewModel Class")
    }

}
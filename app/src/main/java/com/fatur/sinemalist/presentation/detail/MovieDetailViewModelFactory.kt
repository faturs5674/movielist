package com.fatur.sinemalist.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fatur.sinemalist.data.repository.MovieDetailRepository

class MovieDetailViewModelFactory(
    private val repository: MovieDetailRepository,
    private val movieId: Int
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(MovieDetailViewModel::class.java)) {
            return MovieDetailViewModel(
                repository = repository,
                movieId = movieId
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
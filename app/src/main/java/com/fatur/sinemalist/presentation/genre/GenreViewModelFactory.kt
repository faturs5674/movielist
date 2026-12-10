package com.fatur.sinemalist.presentation.genre

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.fatur.sinemalist.data.repository.GenreRepository

class GenreViewModelFactory(private val repository: GenreRepository):ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GenreViewModel::class.java)){
            return GenreViewModel(repository)as T
        }

        throw IllegalArgumentException(
            "unknown ViewModel class"
        )
    }
}
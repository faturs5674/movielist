package com.fatur.sinemalist.di

import androidx.lifecycle.viewmodel.compose.viewModel
import com.fatur.sinemalist.data.remote.RetrofitClient
import com.fatur.sinemalist.data.remote.api.TmdbApi
import com.fatur.sinemalist.data.repository.GenreRepository
import com.fatur.sinemalist.data.repository.MovieDetailRepository
import com.fatur.sinemalist.data.repository.MovieRepository
import com.fatur.sinemalist.presentation.detail.MovieDetailViewModel
import com.fatur.sinemalist.presentation.genre.GenreViewModel
import com.fatur.sinemalist.presentation.movie.MovieViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single<TmdbApi>{
        RetrofitClient.api
    }

    single{ GenreRepository(get()) }
    single { MovieRepository(get()) }
    single { MovieDetailRepository(get()) }

    viewModel{GenreViewModel(get())}

    viewModel { params ->
        MovieViewModel(
            repository = get(),
            genreId = params.get()
        )
    }
    viewModel { params ->
        MovieDetailViewModel(
            repository = get(),
            movieId = params.get()
        )
    }
}
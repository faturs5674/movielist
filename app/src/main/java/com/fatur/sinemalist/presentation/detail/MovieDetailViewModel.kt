package com.fatur.sinemalist.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.fatur.sinemalist.data.model.MovieDetail
import com.fatur.sinemalist.data.repository.MovieDetailRepository
import com.fatur.sinemalist.ui.components.UiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieDetailViewModel (
    private val repository: MovieDetailRepository,
    movieId:Int
):ViewModel(){
    private val _detailState = MutableStateFlow<UiState<MovieDetail>>(UiState.Loading)
    val detailState = _detailState.asStateFlow()

    val reviews = repository.getReviews(movieId).cachedIn(viewModelScope)

    init {
        loadDetail(movieId)
    }

    fun loadDetail(movieId: Int){
        viewModelScope.launch {
            _detailState.value = UiState.Loading
            try {
                val detail =repository.getMovieDetail(movieId)
                _detailState.value = UiState.Success(detail)
            }catch (e:CancellationException){
                throw e
            }catch (e:Exception){
                _detailState.value = UiState.Error(e.message?:"Unable to load movie detail")
            }
        }
    }
}
package com.fatur.sinemalist.presentation.genre

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.network.HttpException
import com.fatur.sinemalist.data.model.Genre
import com.fatur.sinemalist.data.repository.GenreRepository
import com.fatur.sinemalist.ui.components.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okio.IOException

class GenreViewModel(private val repository: GenreRepository):ViewModel()
{
    private val _uiState = MutableStateFlow<UiState<List<Genre>>>(
        UiState.Loading
    )

    val uiState:StateFlow<UiState<List<Genre>>> = _uiState.asStateFlow()

    init {
        loadGenres()
    }

    fun loadGenres(){

        viewModelScope.launch {
            _uiState.value = UiState.Loading

            try {
                val genres = repository.getGenres()

                _uiState.value = if (genres.isEmpty()){
                    UiState.Error("No genres available.")
                }else{
                    UiState.Success(genres)
                }
            }catch (e:IOException){
                _uiState.value = UiState.Error(
                    "unable to connect to server.check your internet connection."
                )
            }catch (e:HttpException){
                _uiState.value =UiState.Error(
                    "server error: ${e.response}"
                )
            }catch (e:Exception){
                _uiState.value = UiState.Error(
                    e.message ?: "something went wrong."
                )
            }
        }
    }
}
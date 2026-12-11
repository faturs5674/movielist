package com.fatur.sinemalist.ui.screens.genre

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fatur.sinemalist.data.model.Genre
import com.fatur.sinemalist.ui.components.GenreCard
import com.fatur.sinemalist.ui.components.UiState
import com.fatur.sinemalist.ui.theme.ErrorColor
import com.fatur.sinemalist.ui.theme.Primary
import com.fatur.sinemalist.ui.theme.TextPrimary
import com.fatur.sinemalist.ui.theme.TextSecondary

@Composable
fun GenreScreen(
    uiState: UiState<List<Genre>>,
    onGenreClick: (Genre) -> Unit,
    onRetry:()->Unit
){
    Column (
        modifier = Modifier.background(Color(0xFF161B22)).fillMaxSize().padding(horizontal = 20.dp)
    ){
        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "cineScope",
            color = Primary,
            fontSize = 16.sp,
            modifier = Modifier.statusBarsPadding()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "discover movies by your favorit genres.",
            color = TextSecondary,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Browse Genres",
            color = TextPrimary,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        when(uiState){
            is UiState.Loading ->{
                Box(modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center){
                    CircularProgressIndicator(
                        color = Primary
                    )
                }
            }
            is UiState.Error -> {
                Column(modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally){
                    Text(
                        text = uiState.message,
                        color = ErrorColor
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = onRetry) {
                        Text("Try Again")
                    }
                }
            }

            is UiState.Success ->{
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(
                        items=uiState.data,
                        key = {it.id}
                    ){
                            genre ->
                        GenreCard(
                            genre = genre,
                            onClick = {onGenreClick(genre)}
                        )
                    }
                }
            }
        }

    }
}
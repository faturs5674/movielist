package com.fatur.sinemalist.ui.screens.movies

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fatur.sinemalist.data.DummyData
import com.fatur.sinemalist.data.Movie
import com.fatur.sinemalist.ui.components.MovieCard
import com.fatur.sinemalist.ui.theme.Primary
import com.fatur.sinemalist.ui.theme.TextPrimary
import com.fatur.sinemalist.ui.theme.TextSecondary

@Composable
fun MovieScreen(
    genreName:String,
    onMovieClick:(Movie) -> Unit,
    onBackClick: () -> Unit
){
    Column (
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)
    ){
        Text(
            text = "< Back",
            color = Primary,
            fontSize = 16.sp,
            modifier = Modifier.statusBarsPadding().clickable { onBackClick() }.padding(top = 24.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))

        Text(text = genreName, color = TextPrimary, fontSize = 28.sp)
        Text(text = "Discover movie in this category", color = TextSecondary, fontSize = 14.sp)

        Spacer(modifier = Modifier.height(24.dp))

        LazyVerticalGrid(columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(bottom =24.dp)
            ) {
            items(
                items = DummyData.movies,
                key = {it.id}
            ){
                movie ->
                MovieCard(
                    movie = movie,
                    onClick = {onMovieClick(movie)}
                )
            }
        }
    }
}

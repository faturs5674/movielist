package com.fatur.sinemalist.ui.screens.movies

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.fatur.sinemalist.data.model.Movie
import com.fatur.sinemalist.presentation.movie.MovieViewModel
import com.fatur.sinemalist.ui.components.MovieCard
import com.fatur.sinemalist.ui.theme.Primary
import com.fatur.sinemalist.ui.theme.SurfaceVariant
import com.fatur.sinemalist.ui.theme.TextPrimary
import com.fatur.sinemalist.ui.theme.TextSecondary

@Composable
fun MovieScreen(
    genreName:String,
    viewModel: MovieViewModel,
    onMovieClick:(Movie) -> Unit,
    onBackClick: () -> Unit
){
    val movies =viewModel.movies.collectAsLazyPagingItems()

    Column (
        modifier = Modifier.background(Color(0xFF161B22)).fillMaxSize().padding(horizontal = 20.dp)
    ){
        Spacer(modifier = Modifier.statusBarsPadding().height(16.dp))

        Surface(
            onClick = onBackClick,
            shape = RoundedCornerShape(50),
            color = SurfaceVariant,
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = Primary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Back",
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = genreName, color = TextPrimary, fontSize = 28.sp)
        Text(text = "Discover movie in this category", color = TextSecondary, fontSize = 14.sp)

        Spacer(modifier = Modifier.height(24.dp))

        when{
            movies.loadState.refresh is LoadState.Loading && movies.itemCount == 0 ->{
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }

            movies.loadState.refresh is LoadState.Error && movies.itemCount ==0 ->{

                Column(modifier = Modifier.align(Alignment.CenterHorizontally),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "failed to load Movies",
                        color = Color.White)
                    Button(onClick = {movies.retry()}) {
                        Text("Try Again")
                    }
                }
            }

            movies.loadState.refresh is LoadState.NotLoading && movies.itemCount == 0 ->{
                Text(
                    text = "no Movies found",
                    color = Color.White,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }

            else -> {
                LazyVerticalGrid(columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    contentPadding = PaddingValues(bottom =24.dp)
                ) {
                    items(
                        movies.itemCount
                    ){
                            index ->
                        val movie = movies[index]
                        if(movie != null){
                            MovieCard(
                                movie = movie,
                                onClick = {onMovieClick(movie)}
                            )
                        }

                    }
                    item(span = { GridItemSpan(maxLineSpan)}){
                        when (movies.loadState.append){
                            is LoadState.Loading ->{
                                Box(
                                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                                    contentAlignment = Alignment.Center
                                ){
                                    CircularProgressIndicator()
                                }
                            }
                            is LoadState.Error ->{
                                Button(
                                    onClick = {movies.retry()},
                                    modifier = Modifier.fillMaxWidth().padding(16.dp)
                                ) { Text("Load More")}
                            }

                            else ->Unit
                        }
                    }
                }
            }
        }





    }
}

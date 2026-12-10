package com.fatur.sinemalist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.fatur.sinemalist.data.DummyData
import com.fatur.sinemalist.data.remote.RetrofitClient
import com.fatur.sinemalist.data.repository.GenreRepository
import com.fatur.sinemalist.presentation.genre.GenreViewModel
import com.fatur.sinemalist.presentation.genre.GenreViewModelFactory
import androidx.compose.runtime.getValue
import com.fatur.sinemalist.ui.screens.detail.MovieDetailScreen
import com.fatur.sinemalist.ui.screens.genre.GenreScreen
import com.fatur.sinemalist.ui.screens.movies.MovieScreen
import com.fatur.sinemalist.ui.theme.SinemalistTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SinemalistTheme {
                SinemaNavigation()
            }
        }
    }
}

@Composable
fun SinemaNavigation() {
    val navController = rememberNavController()

    val repository = androidx.compose.runtime.remember {
        GenreRepository(RetrofitClient.api)
    }

    val factory =androidx.compose.runtime.remember {
        GenreViewModelFactory(repository = repository)
    }

    val genreViewModel:GenreViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
        factory = factory
    )

    val genreUiState by genreViewModel.uiState.collectAsState()

    NavHost(navController =navController, startDestination = "genres"){
        composable("genres") {
            GenreScreen (
                uiState = genreUiState,
                onGenreClick = {
                     genre -> navController.navigate("movies/${genre.id}/${android.net.Uri.encode(genre.name)}")
                },
                onRetry = {
                    genreViewModel.loadGenres()
                }
            )
        }

        composable(
            route="movies/{genreId}/{genreName}",
            arguments = listOf(
                navArgument("genreId"){
                    type = NavType.IntType
                },
                navArgument("genreName"){
                    type =NavType.StringType
                }
            )
        ) {
            entry ->

            val genreName = android.net.Uri.decode(
                entry.arguments?.getString("genreName")?:""
            )

                MovieScreen(
                    genreName = genreName,
                    onMovieClick = {movie ->navController.navigate("detail/${movie.id}")},
                    onBackClick = {
                        navController.popBackStack()
                    }
                )

        }

        composable(
            route = "detail/{movieId}",
            arguments = listOf(
                navArgument("movieId"){
                    type=NavType.IntType
                }
            )
        ) { entry ->

            val movieId = entry.arguments?.getInt("movieId") ?: -1
            val movie = DummyData.movies.find{it.id == movieId}

            if(movie != null){
                MovieDetailScreen(
                    movie = movie,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

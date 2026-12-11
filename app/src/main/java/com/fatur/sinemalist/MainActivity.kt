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
import com.fatur.sinemalist.data.remote.RetrofitClient
import com.fatur.sinemalist.data.repository.GenreRepository
import com.fatur.sinemalist.presentation.genre.GenreViewModel
import com.fatur.sinemalist.presentation.genre.GenreViewModelFactory
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fatur.sinemalist.data.repository.MovieDetailRepository
import com.fatur.sinemalist.data.repository.MovieRepository
import com.fatur.sinemalist.presentation.detail.MovieDetailViewModel
import com.fatur.sinemalist.presentation.detail.MovieDetailViewModelFactory
import com.fatur.sinemalist.presentation.movie.MovieViewModel
import com.fatur.sinemalist.presentation.movie.MovieViewModelFactory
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

    val repository = remember {
        GenreRepository(RetrofitClient.api)
    }

    val movieRepository = remember { MovieRepository(RetrofitClient.api) }

    val movieDetailRepository = remember {
        MovieDetailRepository(RetrofitClient.api)
    }

    val factory =remember {
        GenreViewModelFactory(repository = repository)
    }


    val genreViewModel:GenreViewModel = viewModel(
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

            val genreId = entry.arguments?.getInt("genreId") ?: 0


            val movieFactory = remember (genreId){
                MovieViewModelFactory(repository=movieRepository, genreId = genreId)
            }

            val movieViewModel:MovieViewModel = viewModel(
                factory =movieFactory,
                key ="movie-$genreId"
            )

                MovieScreen(
                    viewModel = movieViewModel,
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
            val movieId = entry.arguments?.getInt("movieId") ?: 0

            val factory = remember(movieId) {
                MovieDetailViewModelFactory(
                    repository = movieDetailRepository,
                    movieId = movieId
                )
            }

            val detailViewModel: MovieDetailViewModel = viewModel(
                key = "detail-$movieId",
                factory = factory
            )

            MovieDetailScreen(
                viewModel = detailViewModel,
                onRetryDetail = {
                    detailViewModel.loadDetail(movieId)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

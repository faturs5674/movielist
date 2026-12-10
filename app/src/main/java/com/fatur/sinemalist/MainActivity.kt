package com.fatur.sinemalist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.fatur.sinemalist.data.DummyData
import com.fatur.sinemalist.data.Genre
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

    NavHost(navController =navController, startDestination = "genres"){
        composable("genres") {
            GenreScreen (
                onGenreClick = {
                     genre -> navController.navigate("movies/${genre.id}")
                }
            )
        }

        composable(
            route="movies/{genreId}",
            arguments = listOf(
                navArgument("genreId"){
                    type = NavType.IntType
                }
            )
        ) {
            entry ->

            val genreId =entry.arguments?.getInt("genreId") ?:-1
            val genre = DummyData.genres.find { it.id ==genreId }

            if(genre != null){
                MovieScreen(
                    genreName = genre.name,
                    onMovieClick = {movie ->navController.navigate("detail/${movie.id}")},
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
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

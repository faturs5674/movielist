package com.fatur.sinemalist.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.fatur.sinemalist.data.model.Movie
import com.fatur.sinemalist.data.model.MovieDetail
import com.fatur.sinemalist.data.model.Review
import com.fatur.sinemalist.data.remote.api.TmdbApi
import com.fatur.sinemalist.data.remote.paging.ReviewPagingSource
import kotlinx.coroutines.flow.Flow

class MovieDetailRepository(
    private val api: TmdbApi
) {

    suspend fun getMovieDetail(movieId:Int):MovieDetail{
        val detail =api.getMovieDetail(movieId)
        val videos = api.getMovieVideos(movieId)

        val trailer = videos.results.firstOrNull {
            it.site.equals("Youtube", ignoreCase = true) &&
                    it.type.equals("Trailer", ignoreCase = true) &&
                    it.official
                            }?:videos.results.firstOrNull{
                                it.site.equals("Youtube", ignoreCase = true) &&
                                        it.type.equals("Trailer", ignoreCase = true)
        }

        return MovieDetail(
            id = detail.id,
            title = detail.title,
            overview = detail.overview,
            posterPath = detail.posterPath,
            backdropPath = detail.backdropPath,
            rating = detail.voteAverage,
            releaseDate = detail.releaseDate,
            runtime = detail.runtime,
            genres = detail.genres.map { it.name },
            trailerKey = trailer?.key
        )
    }


    fun getReviews(movieId: Int): Flow<PagingData<Review>> {

        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                ReviewPagingSource(
                    api = api,
                    movieId = movieId
                )
            }
        ).flow
    }
}
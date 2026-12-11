package com.fatur.sinemalist.data.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import retrofit2.HttpException
import com.fatur.sinemalist.data.model.Movie
import com.fatur.sinemalist.data.remote.api.TmdbApi
import java.io.IOException

class MoviePagingSource(
    private val api:TmdbApi,
    private val genreId:Int
):PagingSource<Int,Movie>() {
    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.prevKey?.plus(1)?:state.closestPageToPosition(position)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page =params.key?:1

        return try {
            val response =api.getMoviesByGenre(
                genreId =genreId,
                page = page
            )
            val movies = response.results.map {dto ->
                Movie(
                    id = dto.id,
                    title = dto.title,
                    overview = dto.overview,
                    posterPath = dto.post_path,
                    rating = dto.vote_average,
                    releaseDate = dto.release_date
                )
            }
            LoadResult.Page(
                data = movies,
                prevKey = if(page ==1) null else page -1,
                nextKey = if(page >= response.total_pages) null else page +1
            )
        }catch (e: IOException){
            LoadResult.Error(e)
        }catch (e:HttpException){
            LoadResult.Error(e)
        }
    }
}
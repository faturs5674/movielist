package com.fatur.sinemalist.data.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import retrofit2.HttpException
import com.fatur.sinemalist.data.model.Review
import com.fatur.sinemalist.data.remote.api.TmdbApi
import java.io.IOException

class ReviewPagingSource (
    private val api:TmdbApi,
    private val movieId:Int
):PagingSource<Int,Review>() {

    override fun getRefreshKey(state: PagingState<Int, Review>): Int? {
        return state.anchorPosition?.let{position -> state.closestPageToPosition(position)?.prevKey?.plus(1)
        ?: state.closestPageToPosition(position)?.nextKey?.minus(1)}
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Review> {
        val page = params.key ?:1

        return try {
            val response = api.getMovieReviews(
                movieId =movieId,
                page = page
            )

            val reviews = response.results.map{ dto ->
                Review(
                    id = dto.id,
                    author = dto.author,
                    content = dto.content,
                    createdAt = dto.createdAt
                )
            }
            LoadResult.Page(
                data = reviews,
                prevKey = if(page ==1) null else page -1,
                nextKey = if(page >= response.totalPages) null else page +1
            )
        }catch (e:IOException){
            LoadResult.Error(e)
        }catch (e:HttpException){
            LoadResult.Error(e)
        }
    }

}
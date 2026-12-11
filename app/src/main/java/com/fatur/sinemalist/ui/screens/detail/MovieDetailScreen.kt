package com.fatur.sinemalist.ui.screens.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.fatur.sinemalist.data.model.MovieDetail
import com.fatur.sinemalist.data.model.Review
import com.fatur.sinemalist.presentation.detail.MovieDetailViewModel
import com.fatur.sinemalist.ui.components.UiState
import com.fatur.sinemalist.ui.components.ReviewCard
import com.fatur.sinemalist.ui.theme.Primary
import com.fatur.sinemalist.ui.theme.SurfaceVariant
import com.fatur.sinemalist.ui.theme.TextPrimary


@Composable
fun MovieDetailScreen(
    viewModel: MovieDetailViewModel,
    onRetryDetail: () -> Unit,
    onBackClick: () -> Unit
) {
    val detailState by viewModel.detailState.collectAsStateWithLifecycle()
    val reviews = viewModel.reviews.collectAsLazyPagingItems()

    val uriHandler = LocalUriHandler.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1117))
    ) {
        when (val state = detailState) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = state.message,
                        color = Color.White
                    )

                    Button(
                        onClick = onRetryDetail
                    ) {
                        Text("Try Again")
                    }
                }
            }

            is UiState.Success -> {
                MovieDetailContent(
                    movie = state.data,
                    reviews = reviews,
                    onRetryReviews = { reviews.retry() },
                    onOpenTrailer = { key ->
                        uriHandler.openUri(
                            "https://www.youtube.com/watch?v=$key"
                        )
                    }
                )
            }
        }

        Surface(
            onClick = onBackClick,
            shape = RoundedCornerShape(50),
            color = SurfaceVariant.copy(alpha = 0.85f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp)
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
    }
}

@Composable
private fun MovieDetailContent(
    movie: MovieDetail,
    reviews: androidx.paging.compose.LazyPagingItems<Review>,
    onRetryReviews: () -> Unit,
    onOpenTrailer: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            AsyncImage(
                model = movie.backdropPath?.let {
                    "https://image.tmdb.org/t/p/w780$it"
                },
                contentDescription = movie.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = movie.title,
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = buildString {
                        append("★ ${"%.1f".format(movie.rating)}")

                        movie.releaseDate?.take(4)?.let {
                            append("  •  $it")
                        }

                        movie.runtime?.let {
                            append("  •  ${it} min")
                        }
                    },
                    color = Color(0xFFFFB547)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = movie.genres.joinToString(" • "),
                    color = Color.LightGray
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Overview",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = movie.overview.ifBlank {
                        "No overview available."
                    },
                    color = Color.LightGray,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Trailer",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (movie.trailerKey != null) {
                    Button(
                        onClick = {
                            onOpenTrailer(movie.trailerKey)
                        }
                    ) {
                        Text("▶ Watch Trailer")
                    }
                } else {
                    Text(
                        text = "No trailer available.",
                        color = Color.LightGray
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Reviews",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (
            reviews.loadState.refresh is LoadState.Loading &&
            reviews.itemCount == 0
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        } else if (
            reviews.loadState.refresh is LoadState.Error &&
            reviews.itemCount == 0
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Failed to load reviews",
                        color = Color.LightGray
                    )

                    Button(onClick = onRetryReviews) {
                        Text("Try Again")
                    }
                }
            }
        } else if (reviews.itemCount == 0) {
            item {
                Text(
                    text = "No reviews available.",
                    color = Color.LightGray,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        items(reviews.itemCount) { index ->
            val review = reviews[index]

            if (review != null) {
                ReviewCard(review)
            }
        }

        item {
            when (reviews.loadState.append) {
                is LoadState.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is LoadState.Error -> {
                    Button(
                        onClick = onRetryReviews,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text("Load More Reviews")
                    }
                }

                else -> Unit
            }
        }
    }
}


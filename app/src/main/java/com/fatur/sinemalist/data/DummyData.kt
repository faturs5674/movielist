package com.fatur.sinemalist.data

data class Genre(
    val id: Int,
    val name: String
)

data class Movie(
    val id: Int,
    val title: String,
    val poster: String,
    val rating: Double,
    val year: String,
    val overview: String
) {
}

data class Review(
    val author: String,
    val content: String
)

object DummyData {

    val genres = listOf(
        Genre(28, "Action"),
        Genre(12, "Adventure"),
        Genre(16, "Animation"),
        Genre(35, "Comedy"),
        Genre(80, "Crime"),
        Genre(18, "Drama"),
        Genre(14, "Fantasy"),
        Genre(27, "Horror"),
        Genre(10749, "Romance"),
        Genre(878, "Science Fiction"),
        Genre(53, "Thriller"),
        Genre(10752, "War")
    )

    val movies = listOf(
        Movie(
            1,
            "Inception",
            "https://image.tmdb.org/t/p/w500/oYuLEt3zVCKq57qu2F8dT7NIa6f.jpg",
            8.8,
            "2010",
            "A thief who steals corporate secrets through dream-sharing technology."
        ),
        Movie(
            2,
            "Interstellar",
            "https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg",
            8.7,
            "2014",
            "A team of explorers travel beyond this galaxy."
        ),
        Movie(
            3,
            "The Dark Knight",
            "https://image.tmdb.org/t/p/w500/qJ2tW6WMUDux911r6m7haRef0WH.jpg",
            9.0,
            "2008",
            "Batman faces the Joker in Gotham City."
        ),
        Movie(
            4,
            "Interstellar",
            "https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg",
            8.7,
            "2014",
            "A team of explorers travel beyond this galaxy."
        )
    )

    val reviews = listOf(
        Review(
            "John Doe",
            "One of the best movies I have ever watched. The storytelling is incredible."
        ),
        Review(
            "Sarah Wilson",
            "Amazing cinematography and soundtrack. Definitely worth watching."
        ),
        Review(
            "Michael",
            "A masterpiece with an unforgettable story."
        )
    )
}
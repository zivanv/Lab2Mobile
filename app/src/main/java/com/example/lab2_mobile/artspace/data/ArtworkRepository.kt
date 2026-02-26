package com.example.lab2_mobile.artspace.data

import com.example.lab2_mobile.R

object ArtworkRepository {
    val artworks = listOf(
        Artwork(
            imageResId = R.drawable.art1,
            titleResId = R.string.art_title_1,
            artistResId = R.string.art_artist_1,
            yearResId = R.string.art_year_1
        ),
        Artwork(
            imageResId = R.drawable.art2,
            titleResId = R.string.art_title_2,
            artistResId = R.string.art_artist_2,
            yearResId = R.string.art_year_2
        ),
        Artwork(
            imageResId = R.drawable.art3,
            titleResId = R.string.art_title_3,
            artistResId = R.string.art_artist_3,
            yearResId = R.string.art_year_3
        )
    )
}
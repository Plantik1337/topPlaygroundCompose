package com.example.topplaygroundcompose.domain.model

data class Song(
    val id: String,
    val name: String,
    val artistName: String,
    val albumName: String?,
    val artworkUrl: String?,
    val previewUrl: String?,
    val url: String?
)


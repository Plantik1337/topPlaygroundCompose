package com.example.topplaygroundcompose.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AppleMusicSearchResponse(
    @SerializedName("results")
    val results: SearchResults?
)

data class SearchResults(
    @SerializedName("songs")
    val songs: SongsData?
)

data class SongsData(
    @SerializedName("data")
    val data: List<SongDto>?
)

data class SongDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("type")
    val type: String,
    @SerializedName("attributes")
    val attributes: SongAttributes
)

data class SongAttributes(
    @SerializedName("name")
    val name: String,
    @SerializedName("artistName")
    val artistName: String,
    @SerializedName("albumName")
    val albumName: String?,
    @SerializedName("artwork")
    val artwork: Artwork?,
    @SerializedName("previews")
    val previews: List<Preview>?,
    @SerializedName("url")
    val url: String?
)

data class Artwork(
    @SerializedName("url")
    val url: String,
    @SerializedName("width")
    val width: Int?,
    @SerializedName("height")
    val height: Int?
)

data class Preview(
    @SerializedName("url")
    val url: String
)


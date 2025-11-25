package com.example.my_project.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ArticleDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String?,
    @SerializedName("url")
    val url: String?,
    @SerializedName("imageUrl")
    val imageUrl: String?,
    @SerializedName("newsSite")
    val newsSite: String?,
    @SerializedName("summary")
    val summary: String?,
    @SerializedName("publishedAt")
    val publishedAt: String?
)



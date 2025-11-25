package com.example.my_project.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Article(
    val id: Int,
    val title: String,
    val url: String,
    val imageUrl: String?,
    val newsSite: String,
    val summary: String,
    val publishedAt: String
) : Parcelable {
    companion object {
        const val DEFAULT_NEWS_SITE = "Unknown Source"
        const val DEFAULT_TITLE = "No Title"
        const val DEFAULT_SUMMARY = "No summary available"
        const val DEFAULT_URL = ""
        const val DEFAULT_PUBLISHED_AT = ""
    }
}


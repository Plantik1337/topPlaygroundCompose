package com.example.my_project.data.remote.dto

data class ArticlesResponseDto(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<ArticleDto>
)



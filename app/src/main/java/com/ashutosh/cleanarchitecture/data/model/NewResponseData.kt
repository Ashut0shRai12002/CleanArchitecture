package com.ashutosh.cleanarchitecture.data.model

data class NewResponseData(
    val articles: List<Article>,
    val status: String,
    val totalResults: Int
)
package com.ashutosh.cleanarchitecture.domain.repository

import com.ashutosh.cleanarchitecture.data.model.Article
import kotlinx.coroutines.flow.Flow

interface SaveNewsRepository {
    suspend fun saveNews(article: Article)
    suspend fun getSaveNews() : Flow<List<Article>>
    suspend fun deleteNews(article: Article)
}
package com.ashutosh.cleanarchitecture.data.repository

import com.ashutosh.cleanarchitecture.data.local.NewsDao
import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.domain.repository.SaveNewsRepository
import kotlinx.coroutines.flow.Flow

class SaveNewsRepositoryImpl(private val dao: NewsDao) : SaveNewsRepository {
    override suspend fun saveNews(article: Article) {
        return dao.upsert(article)
    }

    override suspend fun getSaveNews() : Flow<List<Article>>{
        return dao.getArticles()
    }

    override suspend fun deleteNews(article: Article) {
        return dao.delete(article)
    }

}
package com.ashutosh.cleanarchitecture.data.repository

import com.ashutosh.cleanarchitecture.data.api.NewsApi
import com.ashutosh.cleanarchitecture.data.local.NewsDao
import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.data.model.NewResponseData
import com.ashutosh.cleanarchitecture.domain.repository.NewsRepository


class NewsRepostioryImpl(private val apiService:  NewsApi) : NewsRepository {
    override suspend fun getNews(): NewResponseData {
        return apiService.getNews()
    }



}
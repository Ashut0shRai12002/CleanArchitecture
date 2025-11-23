package com.ashutosh.cleanarchitecture.domain.repository

import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.data.model.NewResponseData

interface NewsRepository {
    suspend fun getNews() : NewResponseData
}
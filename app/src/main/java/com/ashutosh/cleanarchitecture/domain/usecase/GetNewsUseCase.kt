package com.ashutosh.cleanarchitecture.domain.usecase

import com.ashutosh.cleanarchitecture.data.local.NewsDao
import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.data.model.NewResponseData
import com.ashutosh.cleanarchitecture.domain.repository.NewsRepository

class GetNewsUseCase(private val repository: NewsRepository ) {
    suspend operator fun invoke(): NewResponseData {
        return repository.getNews()
    }
}

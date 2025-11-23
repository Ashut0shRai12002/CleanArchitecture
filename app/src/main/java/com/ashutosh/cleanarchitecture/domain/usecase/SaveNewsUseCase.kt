package com.ashutosh.cleanarchitecture.domain.usecase

import com.ashutosh.cleanarchitecture.data.local.NewsDao
import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.domain.repository.NewsRepository
import com.ashutosh.cleanarchitecture.domain.repository.SaveNewsRepository

class SaveNewsUseCase(private val saveNewsRepository: SaveNewsRepository) {
    suspend operator fun invoke(article: Article) {
        return saveNewsRepository.saveNews(article)
    }
}
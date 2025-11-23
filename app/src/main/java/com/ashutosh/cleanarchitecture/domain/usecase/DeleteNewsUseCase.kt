package com.ashutosh.cleanarchitecture.domain.usecase

import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.domain.repository.SaveNewsRepository

class DeleteNewsUseCase(private val saveNewsRepository: SaveNewsRepository) {
    suspend operator fun invoke(article: Article) {
        saveNewsRepository.deleteNews(article)
    }
}
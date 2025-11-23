package com.ashutosh.cleanarchitecture.domain.usecase

import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.data.repository.SaveNewsRepositoryImpl
import com.ashutosh.cleanarchitecture.domain.repository.SaveNewsRepository
import kotlinx.coroutines.flow.Flow

class GetSaveNewsUseCase(private val saveNewsRepository: SaveNewsRepository) {
    suspend operator fun invoke() : Flow<List<Article>>{
        return saveNewsRepository.getSaveNews()
    }
}
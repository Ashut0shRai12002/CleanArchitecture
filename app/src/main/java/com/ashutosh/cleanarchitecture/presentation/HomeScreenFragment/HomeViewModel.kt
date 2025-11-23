package com.ashutosh.cleanarchitecture.presentation.HomeScreenFragment

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashutosh.cleanarchitecture.data.local.NewsDao
import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.data.model.NewResponseData
import com.ashutosh.cleanarchitecture.domain.usecase.GetNewsUseCase
import com.ashutosh.cleanarchitecture.domain.usecase.SaveNewsUseCase
import kotlinx.coroutines.launch

class HomeViewModel(val getNewsUseCase: GetNewsUseCase , val saveNewsUseCase: SaveNewsUseCase): ViewModel() {
    private val _news = MutableLiveData<NewResponseData>()
    val news: LiveData<NewResponseData> = _news

    fun loadNews() {
        viewModelScope.launch {
            val result = getNewsUseCase()
            _news.value = result
        }
    }
    fun saveArticle(article: Article) {
        viewModelScope.launch {
            saveNewsUseCase.invoke(article)
        }
    }
}
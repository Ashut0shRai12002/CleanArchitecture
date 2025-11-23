package com.ashutosh.cleanarchitecture.presentation.BookMarkScreenFragment

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.data.model.NewResponseData
import com.ashutosh.cleanarchitecture.domain.usecase.DeleteNewsUseCase
import com.ashutosh.cleanarchitecture.domain.usecase.GetSaveNewsUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class BookMarkViewModel(    private val getSaveNewsUseCase: GetSaveNewsUseCase , private val deleteNewsUseCase: DeleteNewsUseCase ) :ViewModel(){
    private val _news = MutableLiveData<Flow<List<Article>>>()
    val news: LiveData<Flow<List<Article>>> = _news
    fun getSaveNews(){
        viewModelScope.launch {
            _news.value = getSaveNewsUseCase()
        }
    }
    fun deleteNews(article: Article){
        viewModelScope.launch {
            deleteNewsUseCase(article)
        }
    }

}
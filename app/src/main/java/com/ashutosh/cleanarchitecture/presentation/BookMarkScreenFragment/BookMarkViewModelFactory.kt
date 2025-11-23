package com.ashutosh.cleanarchitecture.presentation.BookMarkScreenFragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ashutosh.cleanarchitecture.domain.usecase.DeleteNewsUseCase
import com.ashutosh.cleanarchitecture.domain.usecase.GetSaveNewsUseCase

class BookMarkViewModelFactory(
    private val getSaveNewsUseCase: GetSaveNewsUseCase,
    private val deleteNewsUseCase: DeleteNewsUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BookMarkViewModel::class.java)) {
            return BookMarkViewModel(getSaveNewsUseCase , deleteNewsUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

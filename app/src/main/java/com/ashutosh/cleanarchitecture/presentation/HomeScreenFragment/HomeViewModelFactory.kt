package com.ashutosh.cleanarchitecture.presentation.HomeScreenFragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ashutosh.cleanarchitecture.domain.usecase.GetNewsUseCase
import com.ashutosh.cleanarchitecture.domain.usecase.SaveNewsUseCase


class HomeViewModelFactory(
    private val getNewsUseCase: GetNewsUseCase,
    private val saveNewsUseCase: SaveNewsUseCase
) : ViewModelProvider.Factory {


    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HomeViewModel(getNewsUseCase, saveNewsUseCase) as T
    }
}

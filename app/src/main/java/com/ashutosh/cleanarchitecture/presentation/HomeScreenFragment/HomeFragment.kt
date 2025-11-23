package com.ashutosh.cleanarchitecture.presentation.HomeScreenFragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.cleanarchitecture.R
import com.ashutosh.cleanarchitecture.data.api.RetrofitInstance
import com.ashutosh.cleanarchitecture.data.local.RoomInstance
import com.ashutosh.cleanarchitecture.data.repository.NewsRepostioryImpl
import com.ashutosh.cleanarchitecture.data.repository.SaveNewsRepositoryImpl
import com.ashutosh.cleanarchitecture.domain.repository.SaveNewsRepository
import com.ashutosh.cleanarchitecture.domain.usecase.GetNewsUseCase
import com.ashutosh.cleanarchitecture.domain.usecase.SaveNewsUseCase

class HomeFragment : Fragment() {

    private lateinit var viewModel: HomeViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. retrofit instance
        val api = RetrofitInstance.api
        val db = RoomInstance.getDatabase(requireContext())
        val dao = db.newsDao
        // 2. repository
        val repository = NewsRepostioryImpl(api )
        val saveNewsRepository = SaveNewsRepositoryImpl(dao)
        // 3. use case
        val useCase = GetNewsUseCase(repository)
        val saveNewsUseCase = SaveNewsUseCase(saveNewsRepository)
        // 4. factory
        val factory = HomeViewModelFactory(useCase, saveNewsUseCase)

        // 5. viewmodel
        viewModel = ViewModelProvider(this, factory)[HomeViewModel::class.java]

        // 6. call API
        viewModel.loadNews()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.newsRecycler)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel.news.observe(viewLifecycleOwner) { response ->
            val adapter = NewsAdapter(response.articles ){
                article ->
                    viewModel.saveArticle(article)
            }
            recyclerView.adapter = adapter
        }
    }
}

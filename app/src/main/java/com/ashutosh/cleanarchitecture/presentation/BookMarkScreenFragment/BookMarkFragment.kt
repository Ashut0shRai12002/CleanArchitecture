package com.ashutosh.cleanarchitecture.presentation.BookMarkScreenFragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.cleanarchitecture.R
import com.ashutosh.cleanarchitecture.data.local.RoomInstance
import com.ashutosh.cleanarchitecture.data.repository.SaveNewsRepositoryImpl
import com.ashutosh.cleanarchitecture.domain.usecase.DeleteNewsUseCase
import com.ashutosh.cleanarchitecture.domain.usecase.GetSaveNewsUseCase
import com.ashutosh.cleanarchitecture.presentation.HomeScreenFragment.NewsAdapter


class BookMarkFragment : Fragment() {

    private lateinit var viewModel: BookMarkViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_book, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Get Database + DAO
        val db = RoomInstance.getDatabase(requireContext())
        val dao = db.newsDao

        // 2. Create Repository
        val repo = SaveNewsRepositoryImpl(dao)

        // 3. Create UseCase
        val useCase = GetSaveNewsUseCase(repo)
        val deleteUseCase = DeleteNewsUseCase(repo)
        // 4. Create ViewModel
        val factory = BookMarkViewModelFactory(useCase , deleteUseCase)
        viewModel = ViewModelProvider(this, factory)[BookMarkViewModel::class.java]

        viewModel.getSaveNews()
        // 5. Observe saved news
        val recyclerView = view.findViewById<RecyclerView>(R.id.newsRecycler)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        viewModel.news.observe(viewLifecycleOwner) { articles ->
            val adapter = SaveNewsAdapter(articles)
            {
                    article ->
                viewModel.deleteNews(article)
            }

            recyclerView.adapter = adapter

        }
    }
}

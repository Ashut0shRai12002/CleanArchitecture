package com.ashutosh.cleanarchitecture.presentation.BookMarkScreenFragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.cleanarchitecture.R
import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.presentation.HomeScreenFragment.NewsAdapter.NewsViewHolder
import com.bumptech.glide.Glide
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class SaveNewsAdapter(
    private val articlesFlow: Flow<List<Article>>,
    private val onBookmarkClick: (Article) -> Unit
) : RecyclerView.Adapter<SaveNewsAdapter.SaveNewsViewHolder>() {

    private val articles = mutableListOf<Article>()  // internal list for RecyclerView

    init {
        // collect the flow INSIDE the adapter
        CoroutineScope(Dispatchers.Main).launch {
            articlesFlow.collect { newList ->
                articles.clear()
                articles.addAll(newList)
                notifyDataSetChanged()
            }
        }
    }

    class SaveNewsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = itemView.findViewById(R.id.newsTitle)
        val description: TextView = itemView.findViewById(R.id.newsDescription)
        val date: TextView = itemView.findViewById(R.id.newsDate)
        val image: ImageView = itemView.findViewById(R.id.newsImage)
        val bookMarkIcon: ImageView = itemView.findViewById(R.id.bookmarkIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SaveNewsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_news, parent, false)
        return SaveNewsViewHolder(view)
    }

    override fun onBindViewHolder(holder: SaveNewsViewHolder, position: Int) {
        val article = articles[position]  // NOW VALID: articles is a list

        holder.title.text = article.title
        holder.description.text = article.description
        holder.date.text = article.publishedAt
//        holder.bookMarkIcon.setBackgroundResource(R.drawable.ic_bookmark_selected)
        holder.bookMarkIcon.setOnClickListener {
            onBookmarkClick(article)
        }

        Glide.with(holder.itemView.context)
            .load(article.urlToImage)
            .into(holder.image)
    }

    override fun getItemCount(): Int = articles.size
}
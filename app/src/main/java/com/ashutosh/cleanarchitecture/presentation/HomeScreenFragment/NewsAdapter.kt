package com.ashutosh.cleanarchitecture.presentation.HomeScreenFragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ashutosh.cleanarchitecture.data.model.Article
import com.ashutosh.cleanarchitecture.R
import com.bumptech.glide.Glide

class NewsAdapter(
    private val articles: List<Article> ,
    private val onBookmarkClick: (Article) -> Unit) :
        RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

        class NewsViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
            val title: TextView = itemView.findViewById(R.id.newsTitle)
            val description: TextView = itemView.findViewById(R.id.newsDescription)
            val date: TextView = itemView.findViewById(R.id.newsDate)
            val image: ImageView = itemView.findViewById(R.id.newsImage)
            val bookMarkIcon: ImageView = itemView.findViewById(R.id.bookmarkIcon)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_news, parent, false)   // 👈 USE YOUR XML HERE
            return NewsViewHolder(view)
        }

        override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
            val article = articles[position]

            holder.title.text = article.title
            holder.description.text = article.description
            holder.date.text = article.publishedAt
            holder.bookMarkIcon.setOnClickListener {
                onBookmarkClick(article)
            }
            Glide.with(holder.itemView.context)
                .load(article.urlToImage)
                .into(holder.image)
        }

        override fun getItemCount(): Int = articles.size
    }

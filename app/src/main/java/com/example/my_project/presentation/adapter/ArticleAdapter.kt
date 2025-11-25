package com.example.my_project.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.my_project.databinding.ItemArticleBinding
import com.example.my_project.domain.model.Article

class ArticleAdapter(
    private val onItemClick: (Article) -> Unit,
    private val onFavoriteClick: (Article) -> Unit,
    private val getFavoriteStatus: ((Int) -> Boolean)? = null
) : ListAdapter<Article, ArticleAdapter.ArticleViewHolder>(ArticleDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleViewHolder {
        val binding = ItemArticleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ArticleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ArticleViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ArticleViewHolder(
        private val binding: ItemArticleBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(article: Article) {
            binding.textViewTitle.text = article.title
            binding.textViewNewsSite.text = article.newsSite
            binding.textViewSummary.text = article.summary

            val isFavorite = getFavoriteStatus?.invoke(article.id) ?: false
            binding.imageButtonFavorite.setImageResource(
                if (isFavorite) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off
            )

            Glide.with(binding.root)
                .load(article.imageUrl)
                .centerCrop()
                .into(binding.imageViewArticle)

            binding.root.setOnClickListener {
                onItemClick(article)
            }

            binding.imageButtonFavorite.setOnClickListener {
                onFavoriteClick(article)
            }
        }
    }

    class ArticleDiffCallback : DiffUtil.ItemCallback<Article>() {
        override fun areItemsTheSame(oldItem: Article, newItem: Article): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Article, newItem: Article): Boolean {
            return oldItem == newItem
        }
    }
}


package com.example.my_project.presentation.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.example.my_project.databinding.FragmentArticleDetailBinding
import com.example.my_project.presentation.viewmodel.ArticleDetailViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

@AndroidEntryPoint
class ArticleDetailFragment : Fragment() {

    private var _binding: FragmentArticleDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ArticleDetailViewModel by viewModels()
    private val args: ArticleDetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArticleDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val article = args.article
        displayArticle(article)
        observeViewModel()
        viewModel.checkFavoriteStatus(article.id)

        binding.imageButtonFavorite.setOnClickListener {
            viewModel.toggleFavorite(article)
        }

        binding.buttonOpenUrl.setOnClickListener {
            openArticleUrl(article.url)
        }
    }

    private fun displayArticle(article: com.example.my_project.domain.model.Article) {
        binding.textViewTitle.text = article.title
        binding.textViewNewsSite.text = article.newsSite
        binding.textViewSummary.text = article.summary

        val dateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
        val displayFormat = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
        try {
            val date = dateFormat.parse(article.publishedAt)
            binding.textViewPublishedAt.text = date?.let { displayFormat.format(it) } ?: article.publishedAt
        } catch (e: Exception) {
            binding.textViewPublishedAt.text = article.publishedAt
        }

        Glide.with(this)
            .load(article.imageUrl)
            .centerCrop()
            .into(binding.imageViewArticle)
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.isFavorite.collect { isFavorite ->
                binding.imageButtonFavorite.setImageResource(
                    if (isFavorite) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off
                )
            }
        }
    }

    private fun openArticleUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}



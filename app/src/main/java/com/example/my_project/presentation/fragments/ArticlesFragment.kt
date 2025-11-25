package com.example.my_project.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.my_project.databinding.FragmentArticlesBinding
import com.example.my_project.presentation.adapter.ArticleAdapter
import com.example.my_project.presentation.viewmodel.ArticlesViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ArticlesFragment : Fragment() {

    private var _binding: FragmentArticlesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ArticlesViewModel by viewModels()
    private lateinit var adapter: ArticleAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentArticlesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = ArticleAdapter(
            onItemClick = { article ->
                val action = ArticlesFragmentDirections.actionArticlesFragmentToArticleDetailFragment(article)
                findNavController().navigate(action)
            },
            onFavoriteClick = { article ->
                viewModel.toggleFavorite(article)
            },
            getFavoriteStatus = { id -> viewModel.getFavoriteStatus(id) }
        )

        binding.recyclerViewArticles.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewArticles.adapter = adapter
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                adapter.submitList(state.articles)
                binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
                binding.textViewError.visibility = if (state.error != null) View.VISIBLE else View.GONE
                binding.recyclerViewArticles.visibility = if (state.isLoading || state.error != null) View.GONE else View.VISIBLE

                if (state.error != null) {
                    binding.textViewError.text = state.error
                }

                if (!state.isLoading && state.articles.isNotEmpty()) {
                    state.articles.forEach { article ->
                        viewModel.checkFavoriteStatus(article.id)
                    }
                }
            }
        }

        lifecycleScope.launch {
            viewModel.favoriteStatusMap.collect {
                adapter.notifyDataSetChanged()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

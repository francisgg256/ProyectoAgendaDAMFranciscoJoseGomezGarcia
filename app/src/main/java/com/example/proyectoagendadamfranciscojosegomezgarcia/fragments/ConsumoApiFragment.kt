package com.example.proyectoagendadamfranciscojosegomezgarcia.fragments

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.example.proyectoagendadamfranciscojosegomezgarcia.adapters.PostAdapter
import kotlinx.coroutines.launch
import com.example.proyectoagendadamfranciscojosegomezgarcia.api.RetrofitClient

class ConsumoApiFragment : Fragment(R.layout.fragment_consumo_api) {

    private lateinit var adapter: PostAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rv = view.findViewById(R.id.rvPosts) as RecyclerView
        adapter = PostAdapter()
        rv.adapter = adapter
        rv.layoutManager = LinearLayoutManager(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val posts = RetrofitClient.api.getPosts()
                adapter.setPosts(posts)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error al cargar datos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}


package com.example.proyectoagendadamfranciscojosegomezgarcia.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.proyectoagendadamfranciscojosegomezgarcia.R
import com.example.proyectoagendadamfranciscojosegomezgarcia.api.Post

class PostViewHolder(v: View) : RecyclerView.ViewHolder(v) {
    private val tvTitle = v.findViewById(R.id.tvPostTitle) as TextView
    private val tvBody = v.findViewById(R.id.tvPostBody) as TextView

    fun bind(post: Post) {
        tvTitle.text = post.title
        tvBody.text = post.body
    }
}

class PostAdapter : RecyclerView.Adapter<PostViewHolder>() {

    private var posts: List<Post> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(v)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(posts[position])
    }

    override fun getItemCount(): Int = posts.size

    fun setPosts(nuevaLista: List<Post>) {
        posts = nuevaLista
        notifyDataSetChanged()
    }
}

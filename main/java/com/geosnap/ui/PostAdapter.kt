package com.geosnap.ui

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.geosnap.R
import com.geosnap.data.Post
import kotlinx.android.synthetic.main.item_post.view.*

class PostAdapter(private var posts: List<Post>, private val onClick: (Post)->Unit) : RecyclerView.Adapter<PostAdapter.VH>() {

    class VH(v: View): RecyclerView.ViewHolder(v)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val p = posts[position]
        holder.itemView.image.load(p.url)
        holder.itemView.tvDescription.text = p.description
        holder.itemView.tvLocation.text = p.location
        holder.itemView.tvUser.text = "@${p.username}"
        holder.itemView.tvRating.text = "${p.averageRating} ★"
        holder.itemView.setOnClickListener { onClick(p) }
        holder.itemView.tvLocation.setOnClickListener {
            // open in external maps
            val ctx = holder.itemView.context
            val uri = Uri.parse("geo:${p.latitude},${p.longitude}?q=${p.latitude},${p.longitude}(${Uri.encode(p.location)})")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            ctx.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = posts.size

    fun updatePosts(newPosts: List<Post>) {
        this.posts = newPosts
        notifyDataSetChanged()
    }
}

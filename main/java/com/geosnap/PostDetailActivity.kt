package com.geosnap

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.geosnap.data.DataProvider
import com.geosnap.data.Post
import kotlinx.android.synthetic.main.activity_post_detail.*
import java.util.*

class PostDetailActivity : AppCompatActivity() {
    private var post: Post? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_post_detail)

        val postId = intent.getStringExtra("postId")
        post = DataProvider.getPosts().find { it.id == postId }

        post?.let {
            imageView.load(it.url)
            tvDescription.text = it.description
            tvLocation.text = it.location
            tvUsername.text = "@${it.username}"
            tvRating.text = String.format(Locale.getDefault(), "%.1f ★", it.averageRating)
            // comments
            tvComments.text = it.comments.joinToString("\n") { c -> "${c.user}: ${c.rating}★ — ${c.text}" }
            btnOpenMaps.setOnClickListener { _ ->
                // open external maps app at coordinates
                val uri = Uri.parse("geo:${it.latitude},${it.longitude}?q=${it.latitude},${it.longitude}(${Uri.encode(it.location)})")
                val intent = Intent(Intent.ACTION_VIEW, uri)
                startActivity(intent)
            }
        }
    }
}

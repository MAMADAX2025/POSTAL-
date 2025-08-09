package com.geosnap

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.geosnap.data.DataProvider
import com.geosnap.ui.PostAdapter
import kotlinx.android.synthetic.main.activity_main.*
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        adapter = PostAdapter(DataProvider.getPosts()) { post ->
            val i = Intent(this, PostDetailActivity::class.java)
            i.putExtra("postId", post.id)
            startActivity(i)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        fabAdd.setOnClickListener {
            startActivity(Intent(this, UploadActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // refresh dataset in case a new post was added
        adapter.updatePosts(DataProvider.getPosts())
    }
}

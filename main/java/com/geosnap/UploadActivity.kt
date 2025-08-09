package com.geosnap

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.geosnap.data.DataProvider
import com.geosnap.data.Post
import com.geosnap.data.Comment
import kotlinx.android.synthetic.main.activity_upload.*
import java.util.*

class UploadActivity : AppCompatActivity() {
    private var selectedImageUri: Uri? = null

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            imagePreview.load(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_upload)

        btnPickImage.setOnClickListener {
            pickImage.launch("image/*")
        }

        btnGetGps.setOnClickListener {
            // Mock GPS -- replace with FusedLocationProvider in a real app
            etLocation.setText("Playa Paraíso, México (20.6296, -87.0739)")
        }

        btnSubmit.setOnClickListener {
            val desc = etDescription.text.toString().ifBlank { "Sin descripción" }
            val loc = etLocation.text.toString().ifBlank { "Ubicación desconocida" }
            val imageUrl = selectedImageUri?.toString() ?: "https://via.placeholder.com/600x400?text=Sin+imagen"

            // create a simple Post and add to provider
            val id = (DataProvider.getPosts().size + 1).toString()
            val newPost = Post(
                id = id,
                type = "photo",
                url = imageUrl,
                description = desc,
                location = loc,
                username = "usuario_android",
                latitude = 0.0,
                longitude = 0.0,
                averageRating = 0.0,
                comments = listOf()
            )
            DataProvider.addPost(newPost)
            Toast.makeText(this, "Publicación creada", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}

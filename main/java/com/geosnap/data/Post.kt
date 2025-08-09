package com.geosnap.data

data class Comment(val user: String, val rating: Int, val text: String)

data class Post(
    val id: String,
    val type: String,
    val url: String,
    val description: String,
    val location: String,
    val username: String,
    val latitude: Double,
    val longitude: Double,
    val averageRating: Double,
    val comments: List<Comment> = listOf()
)
